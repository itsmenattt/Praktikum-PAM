# News Feed Simulator 📰
> **Tugas Praktikum Pertemuan 2 - Pengembangan Aplikasi Mobile (IF25-22017)**  
> **Program Studi Teknik Informatika - Institut Teknologi Sumatera (ITERA)**  
> *Implementasi Advanced Kotlin, Coroutines, dan Flow pada Kotlin Multiplatform (KMP)*

---

## 📌 Ringkasan Proyek

**News Feed Simulator** adalah aplikasi simulasi aliran berita (*reactive stream*) berbasis **Kotlin Multiplatform (KMP)** dan **Compose Multiplatform**. Proyek ini mendemonstrasikan pemrograman asinkron modern menggunakan **Kotlin Coroutines** dan **Kotlin Flow**, dilengkapi dengan arsitektur reaktif menggunakan **StateFlow**, penanganan kesalahan tangguh via operator `.catch` dan coroutine exception handling, serta rangkaian **Unit Test** komprehensif.

---

## 🎯 Pemetaan Kriteria Tugas & Rubrik Penilaian

| Komponen | Bobot | Kriteria Evaluasi | Lokasi Kode | Status |
| :--- | :---: | :--- | :--- | :---: |
| **1. Implementasi Flow** | **25%** | Flow builder (`flow { }`), proses `emit`, dan `collect` berjalan benar setiap 2 detik | [`NewsRepository.kt`](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/news/repository/NewsRepository.kt) & [`NewsFeedViewModel.kt`](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/news/viewmodel/NewsFeedViewModel.kt) | ✅ Selesai |
| **2. Penggunaan Operators** | **20%** | Penerapan operator `.filter`, `.map`, dan `.onEach` secara tepat sasaran | [`NewsRepository.kt`](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/news/repository/NewsRepository.kt) | ✅ Selesai |
| **3. StateFlow Implementation** | **20%** | Manajemen *state* reaktif untuk menyimpan jumlah berita yang sudah dibaca | [`NewsRepository.kt`](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/news/repository/NewsRepository.kt) & [`NewsFeedScreen.kt`](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/news/ui/NewsFeedScreen.kt) | ✅ Selesai |
| **4. Penggunaan Coroutines** | **20%** | Pengambilan detail berita asinkron via `async`/`await` paralel & penentuan `Dispatchers` yang benar | [`NewsRepository.kt`](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/news/repository/NewsRepository.kt) | ✅ Selesai |
| **5. Kode dan Dokumentasi** | **15%** | Penulisan kode bersih (*clean code*), modular, serta README informatif dan lengkap | Repositori & [`README.md`](README.md) | ✅ Selesai |
| **🌟 BONUS** | **+10%** | **Unit test** untuk Flow dan Coroutines + **Error handling** dengan `.catch` & *exception handling* | [`NewsFlowTest.kt`](shared/src/commonTest/kotlin/com/example/myfirstkmpapp/news/NewsFlowTest.kt) & [`NewsCoroutinesTest.kt`](shared/src/commonTest/kotlin/com/example/myfirstkmpapp/news/NewsCoroutinesTest.kt) | ✅ Selesai |

---

## 🛠️ Fitur Utama Aplikasi

### 1. Simulasi Aliran Berita (Kotlin Flow)
- Menggunakan builder `flow { ... }` dengan siklus perulangan dan `delay(2000L)` untuk memancarkan berita baru setiap 2 detik secara non-blocking.
- Dikonsumsi secara reaktif di UI melalui fungsi terminal `collect`.

### 2. Penyaringan Berita Dinamis (Operator `.filter`)
- Pengguna dapat menyaring berita secara langsung berdasarkan kategori: **Semua**, **Teknologi**, **Olahraga**, **Bisnis**, **Hiburan**, dan **Kesehatan**.
- Hanya artikel yang sesuai kriteria kategori yang dialirkan ke antarmuka pengguna.

### 3. Transformasi Data UI & Logging (Operator `.map` & `.onEach`)
- Operator `.map`: Mentransformasi data mentah (`NewsArticle`) menjadi format tampilan yang siap konsumsi (`NewsUiModel`), termasuk label waktu (`HH:mm:ss WIB`), badge kategori, kalkulasi estimasi waktu baca, dan penanda breaking news.
- Operator `.onEach`: Menjalankan *side effect* non-intrusif seperti pencatatan log kedatangan berita baru ke *recent events banner*.

### 4. Pelacakan Status & Jumlah Berita Dibaca (StateFlow)
- Menggunakan pola enkapsulasi Kotlin: `private val _readCount = MutableStateFlow(0)` dan di-expose sebagai read-only `val readCount: StateFlow<Int> = _readCount.asStateFlow()`.
- Menyimpan himpunan `readArticleIds` agar proses membaca artikel bersifat *idempotent* (membaca artikel yang sama berulang kali tidak menduplikasi nilai counter).
- Dilengkapi tombol reset untuk mengembalikan counter ke 0.

### 5. Pengambilan Detail Berita Asinkron (Coroutines `async`/`await`)
- Memanggil `fetchArticleDetailAsync(articleId)` yang dieksekusi di `Dispatchers.Default` (atau diinjeksikan).
- Di dalam `coroutineScope`, mengambil isi artikel (`bodyDeferred = async { ... }`) dan analitik/topik terkait (`analyticsDeferred = async { ... }`) secara **paralel**.
- Menunggu hasil keduanya dengan `.await()`, sehingga total waktu muat setara dengan waktu eksekusi tugas terlama (~300ms, bukan sekuensial ~550ms).

### 🌟 6. Fitur Bonus (+10%): Error Handling & Unit Testing
- **Flow Error Handling**: Operator `.catch { throwable -> emit(fallbackItem) }` menangani error jaringan/aliran dari hulu tanpa menyebabkan aplikasi *crash*, lalu secara mulus memancarkan kartu peringatan pemulihan otomatis.
- **Coroutine Exception Handling**: Pembungkusan fungsi asinkron dengan blok `try-catch` yang mengembalikan `Result<NewsDetail>`, memungkinkan UI menampilkan pesan error yang ramah pengguna.
- **Rangkaian Unit Test Lengkap**:
  - `NewsFlowTest`: Menguji emisi berkala 2 detik (menggunakan virtual time `runTest`), operator `filter`, operator `map`, operator `onEach`, dan penanganan error `.catch`.
  - `NewsStateFlowTest`: Menguji nilai awal 0, penambahan reaktif saat `markAsRead`, idempotensi, dan fungsi reset.
  - `NewsCoroutinesTest`: Menguji keberhasilan `fetchArticleDetailAsync`, pembuktian eksekusi paralel `async/await`, dan penanganan exception coroutine.

---

## 📸 Bukti Pengujian & Tangkapan Layar (Screenshots)

Berikut adalah dokumentasi visual hasil pengujian aplikasi langsung di perangkat Android (TECNO CM5) dan terminal:

| No | Komponen Pengujian | Bukti Tangkapan Layar | Keterangan |
| :---: | :--- | :---: | :--- |
| **1** | **Tampilan Utama & Flow 2s** *(Kriteria 1 & 3)* | ![Tampilan Utama](tempilan_awal.png) | Aliran berita memancarkan data baru setiap 2 detik dan ditransformasikan ke format kartu UI. |
| **2** | **Filter Kategori** *(Kriteria 2)* | ![Filter Kategori](screenshot_filter.png) | Operator `.filter` aktif pada kategori *"Teknologi"*, hanya berita teknologi yang ditampilkan. |
| **3** | **Detail Async & StateFlow** *(Kriteria 4 & 5)* | ![Detail Artikel](tampilan_artikel.png) | Detail dimuat secara paralel (`async/await` 300ms) dan counter StateFlow bertambah menjadi `Dibaca: 1`. |
| **4** | **Bonus Flow Error Recovery** *(Kriteria Bonus +10%)* | ![Uji Flow Catch](tampilan_catch.png) | Operator `.catch` menangkap gangguan aliran dan memancarkan kartu fallback tanpa membuat aplikasi *crash*. |
| **5** | **Bonus Coroutine Exception** *(Kriteria Bonus +10%)* | ![Uji Error Coroutine](screenshot_error_corrouting.png) | Blok `try-catch`/`Result` menangani kegagalan pengambilan data dan menampilkan pesan error informatif. |
| **6** | **Bonus Unit Testing (14 Tests)** *(Kriteria Bonus +10%)* | ![Hasil Unit Test](screenshot_unit_test.png) | Eksekusi `./gradlew :shared:jvmTest --rerun` membuktikan seluruh skenario test `PASSED` 100%. |

---
## 📂 Struktur Direktori Proyek

```
MySecondKMPApp/
├── shared/
│   ├── src/
│   │   ├── commonMain/kotlin/com/example/myfirstkmpapp/
│   │   │   ├── App.kt                          # Entry Composable Multiplatform
│   │   │   └── news/
│   │   │       ├── model/
│   │   │       │   ├── NewsCategory.kt         # Enum kategori berita
│   │   │       │   ├── NewsArticle.kt          # Model data mentah berita
│   │   │       │   ├── NewsUiModel.kt          # Model hasil transformasi untuk UI
│   │   │       │   └── NewsDetail.kt           # Model detail artikel async
│   │   │       ├── data/
│   │   │       │   └── NewsDataSource.kt       # Data sumber berita simulasi
│   │   │       ├── repository/
│   │   │       │   └── NewsRepository.kt       # Implementasi Flow, StateFlow & Coroutines
│   │   │       ├── viewmodel/
│   │   │       │   └── NewsFeedViewModel.kt    # State holder & orkestrasi coroutine UI
│   │   │       └── ui/
│   │   │           └── NewsFeedScreen.kt       # Antarmuka Material3 News Feed Simulator
│   │   │
│   │   └── commonTest/kotlin/com/example/myfirstkmpapp/news/
│   │       ├── NewsFlowTest.kt                 # Unit test Flow & Operators (.catch)
│   │       ├── NewsStateFlowTest.kt            # Unit test StateFlow counter
│   │       └── NewsCoroutinesTest.kt           # Unit test Coroutines async/await & exception
│   └── build.gradle.kts                        # Konfigurasi dependensi KMP
│
├── desktopApp/
│   └── src/main/kotlin/com/example/myfirstkmpapp/
│       ├── main.kt                             # Entry Desktop Compose & Flag Dispatcher
│       └── ConsoleRunner.kt                    # Standalone CLI Simulator untuk terminal
│
├── androidApp/                                 # Target aplikasi Android
├── gradle/
│   └── libs.versions.toml                      # Version catalog Gradle
└── README.md                                   # Dokumentasi lengkap proyek
```

---

## 🚀 Panduan Menjalankan Aplikasi

Pastikan sistem Anda telah terpasang **JDK 17 atau 21**.

### 1. Menjalankan Antarmuka Grafis (Compose Desktop GUI)
Aplikasi desktop menyediakan antarmuka visual lengkap dengan tombol streaming, pemilih kategori, dialog detail artikel, dan tombol pengujian error handling:
```bash
./gradlew :desktopApp:run
```

### 2. Menjalankan Simulator di Mode Terminal / CLI
Jika Anda ingin mengevaluasi atau menjalankan simulator langsung di dalam konsol/terminal tanpa jendela GUI:
```bash
./gradlew :desktopApp:run --args="--console"
```

### 3. Panduan Uji Manual Unit Test di Terminal (Kriteria Bonus +10%)

Proyek ini telah dikonfigurasi dengan `testLogging` aktif di Gradle, sehingga setiap nama skenario test dan statusnya (`PASSED` / `FAILED`) akan **langsung tercetak di layar terminal**.

#### A. Menjalankan Seluruh Unit Test Sekaligus
Untuk mengeksekusi seluruh 14 test case (Flow, StateFlow, Coroutines, dan Error Handling):
```bash
./gradlew :shared:jvmTest --rerun
```

#### B. Menjalankan Uji Manual per Modul / Kelas Tertentu
Jika ingin menguji satu komponen spesifik:

1. **Uji Khusus Flow & Operators (`.filter`, `.map`, `.onEach`, `.catch`)**:
   ```bash
   ./gradlew :shared:jvmTest --tests "com.example.myfirstkmpapp.news.NewsFlowTest"
   ```

2. **Uji Khusus StateFlow Counter (`readCount`, `markAsRead`, `reset`)**:
   ```bash
   ./gradlew :shared:jvmTest --tests "com.example.myfirstkmpapp.news.NewsStateFlowTest"
   ```

3. **Uji Khusus Coroutines (`async/await` paralel & exception handling)**:
   ```bash
   ./gradlew :shared:jvmTest --tests "com.example.myfirstkmpapp.news.NewsCoroutinesTest"
   ```

#### C. Menjalankan Uji Manual untuk Kasus Spesifik (Contoh: Bonus Error Handling)
```bash
# Menguji pemulihan otomatis dari error aliran menggunakan operator .catch
./gradlew :shared:jvmTest --tests "*NewsFlowTest.testBonusCatchOperatorGracefullyRecoversFromStreamError"

# Menguji eksekusi paralel konkuren async/await (terbukti 300ms)
./gradlew :shared:jvmTest --tests "*NewsCoroutinesTest.testAsyncTasksRunInParallelConcurrently"
```

#### D. Contoh Output Terminal yang Dihasilkan
```text
> Task :shared:jvmTest

NewsCoroutinesTest[jvm] > testFetchArticleDetailAsyncSuccess[jvm] PASSED
NewsCoroutinesTest[jvm] > testAsyncTasksRunInParallelConcurrently[jvm] PASSED
NewsCoroutinesTest[jvm] > testBonusCoroutineExceptionHandlingGracefullyFailsWithoutCrashing[jvm] PASSED

NewsFlowTest[jvm] > testBonusCatchOperatorGracefullyRecoversFromStreamError[jvm] PASSED
NewsFlowTest[jvm] > testOnEachOperatorExecutesSideEffectForEachEmission[jvm] PASSED
NewsFlowTest[jvm] > testFlowEmitsEvery2SecondsWithVirtualTime[jvm] PASSED
NewsFlowTest[jvm] > testFilterOperatorFiltersCategoryAccurately[jvm] PASSED
NewsFlowTest[jvm] > testMapOperatorTransformsRawDataToUiModelCorrectly[jvm] PASSED

NewsStateFlowTest[jvm] > testMarkAsReadUpdatesStateFlowAccurately[jvm] PASSED
NewsStateFlowTest[jvm] > testInitialReadCountIsZero[jvm] PASSED
NewsStateFlowTest[jvm] > testMarkAsReadIsIdempotentForSameArticle[jvm] PASSED
NewsStateFlowTest[jvm] > testResetReadStateResetsStateFlowToZero[jvm] PASSED

BUILD SUCCESSFUL
```

Laporan HTML interaktif juga otomatis dibuat di:
`shared/build/reports/tests/jvmTest/index.html`

### 4. Menjalankan di Target Android
```bash
# Build APK Debug
./gradlew :androidApp:assembleDebug

# Atau instal langsung ke emulator/perangkat yang terhubung
./gradlew :androidApp:installDebug
```

---

## 💡 Cuplikan Kode Penting

### 1. Flow Builder & Emisi Berkala (Kriteria 1)
```kotlin
override fun getRawNewsStream(
    intervalMs: Long,
    simulateErrorAtCount: Int
): Flow<NewsArticle> = flow {
    var index = 0
    var emissionCount = 0

    while (true) {
        delay(intervalMs) // Delay non-blocking (default 2000L = 2 detik)
        emissionCount++

        val article = articlesPool[index % articlesPool.size]
        emit(article.copy(id = "${article.id}-$emissionCount"))
        index++
    }
}
```

### 2. Flow Operators: Filter, Map, onEach & Catch (Kriteria 2, 3, dan Bonus)
```kotlin
return getRawNewsStream(intervalMs, simulateErrorAtCount)
    // Operator .filter untuk menyaring kategori yang dipilih
    .filter { article ->
        category == NewsCategory.ALL || article.category == category
    }
    // Operator .map untuk mentransformasi ke format UI model
    .map { article ->
        transformToUiModel(article, isRead = _readArticleIds.value.contains(article.id))
    }
    // Operator .onEach untuk menjalankan side-effect
    .onEach { uiModel ->
        onSideEffect?.invoke(uiModel)
    }
    // Operator .catch untuk penanganan error (Bonus +10%)
    .catch { throwable ->
        emit(createFallbackUiModel(throwable))
    }
```

### 3. StateFlow Read Counter (Kriteria 4)
```kotlin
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
```

### 4. Coroutines Asinkron Paralel `async`/`await` (Kriteria 5)
```kotlin
override suspend fun fetchArticleDetailAsync(
    articleId: String,
    simulateFailure: Boolean
): Result<NewsDetail> = withContext(defaultDispatcher) {
    try {
        if (simulateFailure) throw IllegalStateException("Simulasi kegagalan jaringan")

        coroutineScope {
            // Operasi paralel 1
            val bodyDeferred = async {
                delay(300L)
                generateFullArticleContent(articleId)
            }

            // Operasi paralel 2
            val analyticsDeferred = async {
                delay(250L)
                generateArticleAnalytics(articleId)
            }

            // Menunggu kedua hasil paralel dengan await()
            val body = bodyDeferred.await()
            val (topics, views, sentiment) = analyticsDeferred.await()

            markAsRead(articleId) // Update StateFlow
            Result.success(NewsDetail(articleId, ...))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}
```

---

## 👨‍💻 Pengembang
- **Mata Kuliah**: Pengembangan Aplikasi Mobile (IF25-22017)
- **Topik**: Pertemuan 2 - Advanced Kotlin, Coroutines, dan Flow
- **Institusi**: Institut Teknologi Sumatera (ITERA)