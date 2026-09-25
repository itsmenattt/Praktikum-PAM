package com.example.myfirstkmpapp.news.model

/**
 * Kategori berita untuk News Feed Simulator.
 */
enum class NewsCategory(val displayName: String, val badge: String) {
    ALL("Semua", "🌐"),
    TECHNOLOGY("Teknologi", "💻"),
    SPORTS("Olahraga", "⚽"),
    BUSINESS("Bisnis", "📈"),
    ENTERTAINMENT("Hiburan", "🎬"),
    HEALTH("Kesehatan", "🏥")
}
