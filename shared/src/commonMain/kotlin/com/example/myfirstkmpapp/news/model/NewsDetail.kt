package com.example.myfirstkmpapp.news.model

/**
 * Detail artikel yang dimuat secara asinkron menggunakan Coroutines (async / await).
 */
data class NewsDetail(
    val articleId: String,
    val headline: String,
    val fullBody: String,
    val relatedTopics: List<String>,
    val viewCount: Int,
    val sentiment: String,
    val fetchDurationMs: Long
)
