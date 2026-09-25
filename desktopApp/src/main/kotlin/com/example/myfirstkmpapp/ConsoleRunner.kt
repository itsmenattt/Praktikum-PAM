package com.example.myfirstkmpapp

import com.example.myfirstkmpapp.news.model.NewsCategory
import com.example.myfirstkmpapp.news.repository.NewsRepositoryImpl
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

/**
 * Standalone CLI Runner untuk mendemonstrasikan News Feed Simulator di terminal.
 */
fun runConsoleSimulation() = runBlocking {
    println("==================================================================")
    println("              NEWS FEED SIMULATOR - CLI RUNNER                    ")
    println("       Implementasi Kotlin Coroutines & Flow (Praktikum PAM)      ")
    println("==================================================================")

    val repository = NewsRepositoryImpl()

    // 1. Mengamati StateFlow di background coroutine (Kriteria 4)
    val readCountJob = launch {
        repository.readCount.collect { count ->
            println("📊 [StateFlow Event] Total Berita Dibaca Saat Ini: $count")
        }
    }

    println("\n>>> [1] Memulai Aliran Berita (Kriteria 1, 2, 3: Flow 2s + Filter TECH + Map UiModel + onEach)...")
    val feedJob = launch {
        repository.getTransformedNewsFeed(
            category = NewsCategory.TECHNOLOGY,
            intervalMs = 2000L,
            onSideEffect = { uiModel ->
                println("🔔 [onEach Logger] Item baru lolos saringan: \"${uiModel.headline.take(40)}...\"")
            }
        ).take(3).collect { article ->
            println("\n📰 [Berita Diterima]")
            println("   ID       : ${article.id}")
            println("   Kategori : ${article.categoryBadge}")
            println("   Headline : ${article.headline}")
            println("   Waktu    : ${article.displayTime}")
            println("   Ringkasan: ${article.summarySnippet}")

            // 2. Fetch Detail Menggunakan async / await (Kriteria 5)
            println("   -> Mengambil detail artikel secara async (paralel coroutines)...")
            val detailResult = repository.fetchArticleDetailAsync(article.id)
            detailResult.onSuccess { detail ->
                println("   ✓ Detail berhasil dimuat dalam ${detail.fetchDurationMs}ms (Paralel)!")
                println("     Sentimen: ${detail.sentiment} | Viewers: ${detail.viewCount} | Topik: ${detail.relatedTopics.joinToString()}")
            }.onFailure { err ->
                println("   ✗ Gagal: ${err.message}")
            }
        }
    }

    feedJob.join()

    println("\n>>> [2] Menguji Fitur Bonus: Penanganan Error Flow Menggunakan .catch (+10% Bonus)...")
    repository.getTransformedNewsFeed(
        category = NewsCategory.ALL,
        intervalMs = 300L,
        simulateErrorAtCount = 2
    ).take(2).collect { item ->
        if (item.isErrorFallback) {
            println("🛡️ [Operator .catch Berhasil Menangkap Exception]")
            println("   Fallback Headline : ${item.headline}")
            println("   Fallback Snippet  : ${item.summarySnippet}")
            println("   Status            : Aplikasi tetap berjalan tanpa crash!")
        }
    }

    println("\n>>> [3] Menguji Fitur Bonus: Exception Handling pada Coroutines Async Fetch (+10% Bonus)...")
    val errorResult = repository.fetchArticleDetailAsync("INVALID-ID", simulateFailure = true)
    if (errorResult.isFailure) {
        println("🛡️ [Coroutine Exception Handled]")
        println("   Pesan Exception: ${errorResult.exceptionOrNull()?.message}")
    }

    readCountJob.cancel()
    println("\n==================================================================")
    println("          SELURUH PENGUJIAN FITUR SELESAI DENGAN SUKSES!          ")
    println("==================================================================")
}
