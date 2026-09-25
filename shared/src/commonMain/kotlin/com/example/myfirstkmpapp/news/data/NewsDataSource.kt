package com.example.myfirstkmpapp.news.data

import com.example.myfirstkmpapp.news.model.NewsArticle
import com.example.myfirstkmpapp.news.model.NewsCategory

/**
 * Data source penyedia daftar berita untuk simulator feed.
 */
object NewsDataSource {
    val sampleArticles: List<NewsArticle> = listOf(
        NewsArticle(
            id = "TECH-01",
            title = "Kotlin 2.2 Resmi Dirilis dengan Performa Multiplatform Lebih Cepat",
            summary = "JetBrains mengumumkan rilis Kotlin terbaru dengan optimasi compiler dan interoperabilitas iOS yang lebih mulus.",
            category = NewsCategory.TECHNOLOGY,
            author = "Alex Pratama",
            timestampMs = 1716600000000L,
            isBreaking = true
        ),
        NewsArticle(
            id = "SPORTS-01",
            title = "Timnas Garuda Menang Dramatis di Kualifikasi Piala Asia",
            summary = "Gol menit-menit akhir membawa kemenangan krusial bagi timnas di hadapan ribuan suporter setia.",
            category = NewsCategory.SPORTS,
            author = "Bambang Pamungkas",
            timestampMs = 1716600050000L,
            isBreaking = false
        ),
        NewsArticle(
            id = "BIZ-01",
            title = "Bank Sentral Pertahankan Suku Bunga Acuan untuk Stabilitas Rupiah",
            summary = "Kebijakan moneter diputuskan tetap stabil demi menjaga inflasi dan mendorong pertumbuhan investasi domestik.",
            category = NewsCategory.BUSINESS,
            author = "Citra Lestari",
            timestampMs = 1716600100000L,
            isBreaking = false
        ),
        NewsArticle(
            id = "TECH-02",
            title = "Compose Multiplatform Kini Dukung Animasi Lebih Halus di Desktop & Web",
            summary = "Pembaruan arsitektur rendering Skiko menghadirkan pengalaman 120 FPS konsisten di semua platform.",
            category = NewsCategory.TECHNOLOGY,
            author = "Dewi Anggraini",
            timestampMs = 1716600150000L,
            isBreaking = false
        ),
        NewsArticle(
            id = "ENT-01",
            title = "Film Animasi Lokal Tembus Nominasi Festival Film Internasional",
            summary = "Karya animator berbakat Indonesia kembali mencuri perhatian industri perfilman dunia.",
            category = NewsCategory.ENTERTAINMENT,
            author = "Eko Nugroho",
            timestampMs = 1716600200000L,
            isBreaking = false
        ),
        NewsArticle(
            id = "HEALTH-01",
            title = "Penelitian Baru: Pola Tidur Teratur Kurangi Risiko Burnout pada Programmer",
            summary = "Studi kesehatan menunjukkan hubungan langsung antara kualitas istirahat dengan fokus saat coding.",
            category = NewsCategory.HEALTH,
            author = "Dr. Fajar Hidayat",
            timestampMs = 1716600250000L,
            isBreaking = false
        ),
        NewsArticle(
            id = "SPORTS-02",
            title = "Turnamen Bulutangkis Indonesia Open Siap Digelar di Jakarta",
            summary = "Pemain-pemain top dunia bersiap memperebutkan gelar bergengsi di Istora Senayan pekan depan.",
            category = NewsCategory.SPORTS,
            author = "Gita Wirjawan",
            timestampMs = 1716600300000L,
            isBreaking = false
        ),
        NewsArticle(
            id = "BIZ-02",
            title = "Startup AI Asal Asia Tenggara Raih Pendanaan Seri B Senilai Rp 500 Miliar",
            summary = "Fokus pada integrasi LLM untuk efisiensi rantai pasok manufaktur menjadi daya tarik utama investor.",
            category = NewsCategory.BUSINESS,
            author = "Hendra Setiawan",
            timestampMs = 1716600350000L,
            isBreaking = true
        )
    )
}
