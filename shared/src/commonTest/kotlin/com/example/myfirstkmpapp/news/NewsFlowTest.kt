package com.example.myfirstkmpapp.news

import com.example.myfirstkmpapp.news.model.NewsArticle
import com.example.myfirstkmpapp.news.model.NewsCategory
import com.example.myfirstkmpapp.news.repository.NewsRepositoryImpl
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Unit Test untuk Implementasi Kotlin Flow dan Flow Operators (Kriteria 1, 2, 3, dan Bonus .catch).
 */
@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class NewsFlowTest {

    private val testSeedArticles = listOf(
        NewsArticle("T1", "Tech Headline 1", "Tech Summary 1", NewsCategory.TECHNOLOGY, "Author A", 1000L, isBreaking = true),
        NewsArticle("S1", "Sport Headline 1", "Sport Summary 1", NewsCategory.SPORTS, "Author B", 2000L),
        NewsArticle("T2", "Tech Headline 2", "Tech Summary 2", NewsCategory.TECHNOLOGY, "Author C", 3000L),
        NewsArticle("B1", "Biz Headline 1", "Biz Summary 1", NewsCategory.BUSINESS, "Author D", 4000L)
    )

    @Test
    fun testFlowEmitsEvery2SecondsWithVirtualTime() = runTest {
        val repository = NewsRepositoryImpl(testSeedArticles)

        val startTime = currentTime
        // Ambil 3 emisi pertama
        val emitted = repository.getRawNewsStream(intervalMs = 2000L).take(3).toList()
        val totalTime = currentTime - startTime

        // Setiap emisi jeda 2 detik (2000ms) * 3 = 6000ms virtual delay
        assertEquals(3, emitted.size)
        assertEquals(6000L, totalTime, "Flow harus menunda 2000ms per emisi")
    }

    @Test
    fun testFilterOperatorFiltersCategoryAccurately() = runTest {
        val repository = NewsRepositoryImpl(testSeedArticles)

        // Filter hanya kategori TECHNOLOGY
        val techFeed = repository.getTransformedNewsFeed(
            category = NewsCategory.TECHNOLOGY,
            intervalMs = 100L
        ).take(4).toList()

        assertEquals(4, techFeed.size)
        techFeed.forEach { item ->
            assertEquals(NewsCategory.TECHNOLOGY, item.category, "Hanya kategori TECHNOLOGY yang boleh lolos filter")
            assertTrue(item.categoryBadge.contains("Teknologi"))
        }
    }

    @Test
    fun testMapOperatorTransformsRawDataToUiModelCorrectly() = runTest {
        val repository = NewsRepositoryImpl(testSeedArticles)

        val firstItem = repository.getTransformedNewsFeed(
            category = NewsCategory.ALL,
            intervalMs = 50L
        ).first()

        // Verifikasi transformasi dari NewsArticle ke NewsUiModel
        assertTrue(firstItem.headline.contains("🚨 [BREAKING] Tech Headline 1"), "Map harus memformat headline breaking")
        assertTrue(firstItem.categoryBadge.contains("💻 Teknologi"))
        assertTrue(firstItem.authorTag.contains("Penulis: Author A"))
        assertFalse(firstItem.isRead)
        assertFalse(firstItem.isErrorFallback)
    }

    @Test
    fun testOnEachOperatorExecutesSideEffectForEachEmission() = runTest {
        val repository = NewsRepositoryImpl(testSeedArticles)
        val recordedEvents = mutableListOf<String>()

        repository.getTransformedNewsFeed(
            category = NewsCategory.ALL,
            intervalMs = 50L,
            onSideEffect = { uiModel ->
                recordedEvents.add(uiModel.id)
            }
        ).take(3).toList()

        assertEquals(3, recordedEvents.size, "Operator .onEach harus dipanggil tepat satu kali per item yang dipancarkan")
    }

    @Test
    fun testBonusCatchOperatorGracefullyRecoversFromStreamError() = runTest {
        val repository = NewsRepositoryImpl(testSeedArticles)

        // Simulasi error pada emisi ke-2
        val items = repository.getTransformedNewsFeed(
            category = NewsCategory.ALL,
            intervalMs = 50L,
            simulateErrorAtCount = 2
        ).take(2).toList()

        assertEquals(2, items.size)
        val secondItem = items[1]

        // Item kedua harus berupa model fallback yang dipancarkan oleh operator .catch
        assertTrue(secondItem.isErrorFallback, "Operator .catch harus menghasilkan item fallback saat terjadi kegagalan aliran")
        assertTrue(secondItem.headline.contains("Terjadi Gangguan"))
        assertTrue(secondItem.summarySnippet.contains("Error tertangkap melalui .catch"))
    }
}
