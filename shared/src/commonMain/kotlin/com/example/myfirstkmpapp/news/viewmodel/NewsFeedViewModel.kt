package com.example.myfirstkmpapp.news.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstkmpapp.news.model.NewsCategory
import com.example.myfirstkmpapp.news.model.NewsDetail
import com.example.myfirstkmpapp.news.model.NewsUiModel
import com.example.myfirstkmpapp.news.repository.NewsRepository
import com.example.myfirstkmpapp.news.repository.NewsRepositoryImpl
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * State untuk NewsFeedScreen.
 */
data class NewsFeedUiState(
    val isStreaming: Boolean = false,
    val selectedCategory: NewsCategory = NewsCategory.ALL,
    val articles: List<NewsUiModel> = emptyList(),
    val isDetailLoading: Boolean = false,
    val selectedArticleDetail: NewsDetail? = null,
    val errorMessage: String? = null,
    val recentLogMessage: String = "Siap menerima aliran berita."
)

/**
 * ViewModel untuk News Feed Simulator.
 * Mengkoordinasikan Flow, StateFlow, dan Coroutines dengan UI.
 */
class NewsFeedViewModel(
    val repository: NewsRepository = NewsRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(NewsFeedUiState())
    val uiState: StateFlow<NewsFeedUiState> = _uiState.asStateFlow()

    // StateFlow langsung dari repository untuk jumlah berita yang sudah dibaca (Kriteria 4)
    val readCount: StateFlow<Int> = repository.readCount

    private var feedCollectionJob: Job? = null

    init {
        // Otomatis mulai stream saat inisialisasi
        startFeed()
    }

    /**
     * Memulai aliran berita baru menggunakan Flow (Kriteria 1).
     */
    fun startFeed(simulateErrorAtCount: Int = -1) {
        feedCollectionJob?.cancel()

        _uiState.update {
            it.copy(
                isStreaming = true,
                errorMessage = null,
                recentLogMessage = if (simulateErrorAtCount > 0)
                    "⚠️ Mode simulasi error aktif (.catch test)"
                else
                    "📡 Aliran berita aktif (setiap 2 detik)..."
            )
        }

        feedCollectionJob = viewModelScope.launch {
            repository.getTransformedNewsFeed(
                category = _uiState.value.selectedCategory,
                intervalMs = 2000L,
                simulateErrorAtCount = simulateErrorAtCount,
                onSideEffect = { uiModel ->
                    // Operator onEach: side-effect log
                    _uiState.update {
                        it.copy(recentLogMessage = "🔔 Berita baru diterima: [${uiModel.category.displayName}] ${uiModel.headline.take(30)}...")
                    }
                }
            ).collect { newArticle ->
                // Menerima hasil emisi dari Flow dan menambahkan ke daftar
                _uiState.update { current ->
                    // Masukkan berita terbaru di paling atas, batasi maksimal 20 item
                    val updatedList = (listOf(newArticle) + current.articles).take(20)
                    current.copy(articles = updatedList)
                }
            }
        }
    }

    /**
     * Menjeda aliran berita.
     */
    fun pauseFeed() {
        feedCollectionJob?.cancel()
        feedCollectionJob = null
        _uiState.update {
            it.copy(
                isStreaming = false,
                recentLogMessage = "⏸️ Aliran berita dijeda."
            )
        }
    }

    /**
     * Mengubah filter kategori (Kriteria 2).
     */
    fun selectCategory(category: NewsCategory) {
        if (_uiState.value.selectedCategory == category) return

        _uiState.update {
            it.copy(
                selectedCategory = category,
                articles = emptyList() // Bersihkan list untuk menampilkan kategori terpilih
            )
        }

        if (_uiState.value.isStreaming) {
            startFeed()
        }
    }

    /**
     * Membuka detail berita menggunakan Coroutines async/await (Kriteria 5 & Bonus Exception Handling).
     */
    fun openArticleDetail(articleId: String, simulateFailure: Boolean = false) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isDetailLoading = true,
                    selectedArticleDetail = null,
                    errorMessage = null
                )
            }

            // Memanggil suspend function yang menjalankan async/await secara paralel
            val result = repository.fetchArticleDetailAsync(articleId, simulateFailure)

            result.onSuccess { detail ->
                // Tandai juga di list UI bahwa artikel sudah dibaca
                _uiState.update { current ->
                    val updatedArticles = current.articles.map { item ->
                        if (item.id == articleId) item.copy(isRead = true) else item
                    }
                    current.copy(
                        isDetailLoading = false,
                        selectedArticleDetail = detail,
                        articles = updatedArticles,
                        recentLogMessage = "📖 Artikel #${detail.articleId} dibaca. Counter bertambah!"
                    )
                }
            }.onFailure { throwable ->
                // BONUS: Penanganan exception coroutine
                _uiState.update {
                    it.copy(
                        isDetailLoading = false,
                        errorMessage = "Gagal memuat detail artikel: ${throwable.message}"
                    )
                }
            }
        }
    }

    /**
     * Menutup modal detail.
     */
    fun dismissDetail() {
        _uiState.update { it.copy(selectedArticleDetail = null) }
    }

    /**
     * Menutup pesan error.
     */
    fun dismissError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    /**
     * Memicu simulasi error aliran Flow untuk mendemonstrasikan operator .catch (Bonus +10%).
     */
    fun triggerSimulatedFlowError() {
        startFeed(simulateErrorAtCount = 2)
    }

    /**
     * Reset counter berita yang sudah dibaca (Kriteria 4).
     */
    fun resetReadCount() {
        repository.resetReadState()
        _uiState.update { current ->
            val unreadArticles = current.articles.map { it.copy(isRead = false) }
            current.copy(
                articles = unreadArticles,
                recentLogMessage = "🔄 Counter bacaan di-reset ke 0."
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        feedCollectionJob?.cancel()
    }
}
