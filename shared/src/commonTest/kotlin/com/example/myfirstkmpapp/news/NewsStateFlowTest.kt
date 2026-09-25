package com.example.myfirstkmpapp.news

import com.example.myfirstkmpapp.news.repository.NewsRepositoryImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Unit Test untuk Implementasi StateFlow (Kriteria 4).
 */
class NewsStateFlowTest {

    @Test
    fun testInitialReadCountIsZero() = runTest {
        val repository = NewsRepositoryImpl()
        assertEquals(0, repository.readCount.value, "Nilai awal StateFlow readCount harus 0")
        assertEquals(0, repository.readCount.first(), "StateFlow harus langsung memancarkan nilai awal 0")
    }

    @Test
    fun testMarkAsReadUpdatesStateFlowAccurately() = runTest {
        val repository = NewsRepositoryImpl()

        repository.markAsRead("TECH-01")
        assertEquals(1, repository.readCount.value, "StateFlow harus bertambah 1 setelah artikel ditandai dibaca")
        assertTrue(repository.readArticleIds.value.contains("TECH-01"))

        repository.markAsRead("SPORTS-01")
        assertEquals(2, repository.readCount.value, "StateFlow harus bertambah menjadi 2")
        assertTrue(repository.readArticleIds.value.contains("SPORTS-01"))
    }

    @Test
    fun testMarkAsReadIsIdempotentForSameArticle() = runTest {
        val repository = NewsRepositoryImpl()

        repository.markAsRead("TECH-01")
        repository.markAsRead("TECH-01") // Baca ulang artikel yang sama
        repository.markAsRead("TECH-01")

        assertEquals(1, repository.readCount.value, "Membaca artikel yang sama berulang kali tidak boleh menduplikasi hitungan")
    }

    @Test
    fun testResetReadStateResetsStateFlowToZero() = runTest {
        val repository = NewsRepositoryImpl()

        repository.markAsRead("TECH-01")
        repository.markAsRead("TECH-02")
        assertEquals(2, repository.readCount.value)

        repository.resetReadState()
        assertEquals(0, repository.readCount.value, "Reset harus mengembalikan StateFlow readCount ke 0")
        assertTrue(repository.readArticleIds.value.isEmpty(), "Daftar ID yang dibaca harus kosong")
    }
}
