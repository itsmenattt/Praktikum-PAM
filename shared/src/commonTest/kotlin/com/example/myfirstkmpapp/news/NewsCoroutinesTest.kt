package com.example.myfirstkmpapp.news

import com.example.myfirstkmpapp.news.repository.NewsRepositoryImpl
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/**
 * Unit Test untuk Coroutines (async / await) dan Exception Handling (Kriteria 5 & Bonus).
 */
@OptIn(ExperimentalCoroutinesApi::class)
class NewsCoroutinesTest {

    @Test
    fun testFetchArticleDetailAsyncSuccess() = runTest {
        val repository = NewsRepositoryImpl(defaultDispatcher = StandardTestDispatcher(testScheduler))

        val result = repository.fetchArticleDetailAsync("TECH-01")

        assertTrue(result.isSuccess, "Pemanggilan async harus berhasil")
        val detail = result.getOrNull()
        assertNotNull(detail)
        assertEquals("TECH-01", detail.articleId)
        assertTrue(detail.fullBody.contains("KONTEN LENGKAP ARTIKEL"))
        assertTrue(detail.relatedTopics.isNotEmpty())

        // Memverifikasi bahwa artikel otomatis ditandai sebagai dibaca di StateFlow
        assertEquals(1, repository.readCount.value, "Membuka detail artikel harus mengupdate StateFlow readCount")
    }

    @Test
    fun testAsyncTasksRunInParallelConcurrently() = runTest {
        val repository = NewsRepositoryImpl(defaultDispatcher = StandardTestDispatcher(testScheduler))

        val startTime = currentTime
        val result = repository.fetchArticleDetailAsync("TECH-01")
        val elapsedVirtualTime = currentTime - startTime

        assertTrue(result.isSuccess)
        // bodyDeferred delay 300ms, analyticsDeferred delay 250ms
        // Karena berjalan paralel (async), total waktu virtual adalah max(300, 250) = 300ms, bukan sequential 550ms!
        assertEquals(300L, elapsedVirtualTime, "Eksekusi coroutine async { } harus berjalan secara paralel (300ms)")
    }

    @Test
    fun testBonusCoroutineExceptionHandlingGracefullyFailsWithoutCrashing() = runTest {
        val repository = NewsRepositoryImpl(defaultDispatcher = StandardTestDispatcher(testScheduler))

        // Uji kasus kegagalan coroutine (simulateFailure = true)
        val result = repository.fetchArticleDetailAsync("ERR-999", simulateFailure = true)

        assertTrue(result.isFailure, "Exception harus ditangkap dan dikembalikan sebagai Result.failure")
        val exception = result.exceptionOrNull()
        assertNotNull(exception)
        assertTrue(exception.message?.contains("Simulasi Coroutine Exception") == true)

        // Memastikan state counter tidak corrupt
        assertEquals(0, repository.readCount.value)
    }
}
