package com.example.myfirstkmpapp.news.model

/**
 * Model tampilan UI hasil transformasi data mentah menggunakan operator .map.
 */
data class NewsUiModel(
    val id: String,
    val headline: String,
    val categoryBadge: String,
    val category: NewsCategory,
    val displayTime: String,
    val readingTime: String,
    val summarySnippet: String,
    val authorTag: String,
    val isRead: Boolean = false,
    val isErrorFallback: Boolean = false
)
