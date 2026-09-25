package com.example.myfirstkmpapp.news.model

/**
 * Model data mentah berita yang dipancarkan oleh simulator Flow.
 */
data class NewsArticle(
    val id: String,
    val title: String,
    val summary: String,
    val category: NewsCategory,
    val author: String,
    val timestampMs: Long,
    val isBreaking: Boolean = false
)
