package com.example.myfirstkmpapp.news.repository

import com.example.myfirstkmpapp.news.data.NewsDataSource
import com.example.myfirstkmpapp.news.model.NewsArticle
import com.example.myfirstkmpapp.news.model.NewsCategory
import com.example.myfirstkmpapp.news.model.NewsDetail
import com.example.myfirstkmpapp.news.model.NewsUiModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.withContext

/**
 * Interface Repository untuk News Feed Simulator.
 */
interface NewsRepository {
    /**
     * StateFlow untuk menyimpan jumlah berita yang sudah dibaca (Kriteria 4).
     */
    val readCount: StateFlow<Int>

    /**
     * StateFlow untuk menyimpan kumpulan ID berita yang sudah dibaca.
     */
    val readArticleIds: StateFlow<Set<String>>

    /**
     * Memancarkan data berita mentah secara berkala (default setiap 2 detik) menggunakan Flow (Kriteria 1).
     */
    fun getRawNewsStream(
        intervalMs: Long = 2000L,
        simulateErrorAtCount: Int = -1
    ): Flow<NewsArticle>

    /**
     * Mengalirkan data berita yang sudah difilter (Kriteria 2), ditransformasi (Kriteria 3),
     * diamati via onEach, serta diproteksi dengan .catch (Bonus).
     */
    fun getTransformedNewsFeed(
        category: NewsCategory = NewsCategory.ALL,
        intervalMs: Long = 2000L,
        simulateErrorAtCount: Int = -1,
        onSideEffect: ((NewsUiModel) -> Unit)? = null
    ): Flow<NewsUiModel>

    /**
     * Menandai artikel sebagai dibaca dan mengupdate StateFlow (Kriteria 4).
     */
    fun markAsRead(articleId: String)

    /**
     * Mereset counter dan status baca.
     */
    fun resetReadState()

    /**
     * Mengambil detail berita secara asinkron menggunakan Coroutines async/await (Kriteria 5 & Bonus Exception Handling).
     */
    suspend fun fetchArticleDetailAsync(
        articleId: String,
        simulateFailure: Boolean = false
    ): Result<NewsDetail>
}

/**
 * Implementasi konkret NewsRepository.
 */
class NewsRepositoryImpl(
    private val articlesPool: List<NewsArticle> = NewsDataSource.sampleArticles,
    private val defaultDispatcher: CoroutineDispatcher = Dispatchers.Default
) : NewsRepository {

    // -------------------------------------------------------------
    // FITUR 4: StateFlow untuk menyimpan jumlah berita yang sudah dibaca
    // -------------------------------------------------------------
    private val _readArticleIds = MutableStateFlow<Set<String>>(emptySet())
    override val readArticleIds: StateFlow<Set<String>> = _readArticleIds.asStateFlow()

    private val _readCount = MutableStateFlow(0)
    override val readCount: StateFlow<Int> = _readCount.asStateFlow()

    override fun markAsRead(articleId: String) {
        val currentIds = _readArticleIds.value
        if (!currentIds.contains(articleId)) {
            val updated = currentIds + articleId
            _readArticleIds.value = updated
            _readCount.value = updated.size
        }
    }

    override fun resetReadState() {
        _readArticleIds.value = emptySet()
        _readCount.value = 0
    }

    // -------------------------------------------------------------
    // FITUR 1: Flow yang mensimulasikan data berita baru setiap 2 detik
    // -------------------------------------------------------------
    override fun getRawNewsStream(
        intervalMs: Long,
        simulateErrorAtCount: Int
    ): Flow<NewsArticle> = flow {
        var index = 0
        var emissionCount = 0

        while (true) {
            // Delay non-blocking sesuai interval (default 2 detik = 2000L)
            delay(intervalMs)
            emissionCount++

            // Simulasi error untuk membuktikan penanganan .catch (Bonus)
            if (simulateErrorAtCount > 0 && emissionCount >= simulateErrorAtCount) {
                throw IllegalStateException("Simulasi kegagalan server: Aliran berita terputus pada emisi ke-$emissionCount")
            }

            val article = articlesPool[index % articlesPool.size]
            // Buat instance unik per emisi
            val dynamicArticle = article.copy(
                id = "${article.id}-$emissionCount",
                timestampMs = article.timestampMs + (emissionCount * 1000L)
            )

            emit(dynamicArticle)
            index++
        }
    }

    // -------------------------------------------------------------
    // FITUR 2 & 3: Filter berita & Transform format menggunakan Operators
    // + BONUS: .catch error handling
    // -------------------------------------------------------------
    override fun getTransformedNewsFeed(
        category: NewsCategory,
        intervalMs: Long,
        simulateErrorAtCount: Int,
        onSideEffect: ((NewsUiModel) -> Unit)?
    ): Flow<NewsUiModel> {
        return getRawNewsStream(intervalMs, simulateErrorAtCount)
            // FITUR 2: Operator .filter berdasarkan kategori tertentu
            .filter { article ->
                category == NewsCategory.ALL || article.category == category
            }
            // FITUR 3: Operator .map untuk mentransformasi ke format UI model
            .map { article ->
                val isArticleRead = _readArticleIds.value.contains(article.id)
                transformToUiModel(article, isArticleRead)
            }
            // RUBRIK: Operator .onEach untuk pencatatan side-effect
            .onEach { uiModel ->
                onSideEffect?.invoke(uiModel)
            }
            // BONUS (+10%): Penanganan error dengan operator .catch
            .catch { throwable ->
                emit(
                    NewsUiModel(
                        id = "FALLBACK-ERR",
                        headline = "⚠️ Terjadi Gangguan Aliran Berita",
                        categoryBadge = "⚠️ Peringatan",
                        category = NewsCategory.ALL,
                        displayTime = "Baru Saja",
                        readingTime = "0 min",
                        summarySnippet = "Error tertangkap melalui .catch: ${throwable.message ?: "Koneksi terganggu"}. Sistem tetap aman!",
                        authorTag = "Auto-Recovery Engine",
                        isRead = false,
                        isErrorFallback = true
                    )
                )
            }
    }

    // -------------------------------------------------------------
    // FITUR 5: Coroutines untuk mengambil detail berita secara async
    // + BONUS: Exception Handling dengan try-catch & Result
    // -------------------------------------------------------------
    override suspend fun fetchArticleDetailAsync(
        articleId: String,
        simulateFailure: Boolean
    ): Result<NewsDetail> = withContext(defaultDispatcher) {
        val startTimestamp = 1000L // Marker acuan

        try {
            if (simulateFailure) {
                throw IllegalStateException("Koneksi gagal saat mengambil detail artikel untuk ID $articleId (Simulasi Coroutine Exception)")
            }

            // Menjalankan dua operasi asinkron secara paralel dengan async/await
            coroutineScope {
                val fullBodyDeferred = async {
                    // Simulasi I/O / database retrieval (non-blocking)
                    delay(300L)
                    generateFullArticleContent(articleId)
                }

                val analyticsDeferred = async {
                    // Simulasi analytics computation secara paralel
                    delay(250L)
                    generateArticleAnalytics(articleId)
                }

                // Menunggu kedua hasil paralel dengan await()
                val bodyText = fullBodyDeferred.await()
                val (topics, views, sentiment) = analyticsDeferred.await()

                val detail = NewsDetail(
                    articleId = articleId,
                    headline = "Detail Lengkap Artikel #$articleId",
                    fullBody = bodyText,
                    relatedTopics = topics,
                    viewCount = views,
                    sentiment = sentiment,
                    fetchDurationMs = 300L // Total waktu eksekusi paralel (~300ms, bukan 300+250=550ms)
                )

                // Otomatis tandai sebagai dibaca saat detail berhasil dibuka
                markAsRead(articleId)

                Result.success(detail)
            }
        } catch (e: Exception) {
            // BONUS: Exception handling aman tanpa crash
            Result.failure(e)
        }
    }

    // -------------------------------------------------------------
    // Helper Transformers & Mock Generator
    // -------------------------------------------------------------
    private fun transformToUiModel(article: NewsArticle, isRead: Boolean): NewsUiModel {
        val prefix = if (article.isBreaking) "🚨 [BREAKING] " else ""
        val readingEstimate = "${(article.summary.length / 50).coerceAtLeast(1)} min baca"

        return NewsUiModel(
            id = article.id,
            headline = "$prefix${article.title}",
            categoryBadge = "${article.category.badge} ${article.category.displayName}",
            category = article.category,
            displayTime = formatTime(article.timestampMs),
            readingTime = readingEstimate,
            summarySnippet = article.summary,
            authorTag = "Penulis: ${article.author}",
            isRead = isRead,
            isErrorFallback = false
        )
    }

    private fun formatTime(timestampMs: Long): String {
        val seconds = (timestampMs / 1000) % 60
        val minutes = (timestampMs / (1000 * 60)) % 60
        val hours = (timestampMs / (1000 * 60 * 60)) % 24
        return "${hours.toString().padStart(2, '0')}:${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')} WIB"
    }

    private fun generateFullArticleContent(articleId: String): String {
        return """
            KONTEN LENGKAP ARTIKEL [$articleId]
            
            Di era modern pengembangan aplikasi mobile, Kotlin Multiplatform (KMP) semakin mempercepat adopsi teknologi lintas platform.
            Dengan dukungan Coroutines dan Kotlin Flow, pengembang dapat menyusun alur data yang reaktif, non-blocking, serta menjaga UI tetap lancar.
            
            Artikel ini membedah bagaimana pendekatan asinkron modern mengurangi penggunaan resource thread secara signifikan melalui suspend functions dan structured concurrency.
        """.trimIndent()
    }

    private fun generateArticleAnalytics(articleId: String): Triple<List<String>, Int, String> {
        val topics = listOf("KMP", "Coroutines", "Reactive Programming", "Mobile Architecture")
        val views = 1420 + (articleId.hashCode() % 500).coerceAtLeast(0)
        val sentiment = "Sangat Positif (94%)"
        return Triple(topics, views, sentiment)
    }
}
