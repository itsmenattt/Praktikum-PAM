package com.example.myfirstkmpapp.news.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstkmpapp.news.model.NewsCategory
import com.example.myfirstkmpapp.news.model.NewsDetail
import com.example.myfirstkmpapp.news.model.NewsUiModel
import com.example.myfirstkmpapp.news.viewmodel.NewsFeedViewModel

/**
 * Antarmuka standar dan sederhana untuk tugas praktikum News Feed Simulator.
 * Dibuat bersih, fungsional, dan mudah dipahami sesuai standar tugas kuliah.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsFeedScreen(
    viewModel: NewsFeedViewModel = remember { NewsFeedViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()
    val readCount by viewModel.readCount.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "News Feed Simulator",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Praktikum PAM - Pertemuan 2",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    // Counter StateFlow (Kriteria 4)
                    Text(
                        text = "Dibaca: $readCount",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(end = 4.dp)
                    )
                    TextButton(onClick = { viewModel.resetReadCount() }) {
                        Text("Reset", fontSize = 12.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // ---------------------------------------------------------
            // 1. Panel Kontrol Sederhana (Status, Tombol Mulai/Jeda, dan Uji Praktikum)
            // ---------------------------------------------------------
            OutlinedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    // Status stream & Tombol kendali utama
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (uiState.isStreaming) "Status: Streaming aktif (2 detik)" else "Status: Streaming dijeda",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (uiState.isStreaming) Color(0xFF1B5E20) else Color(0xFFB71C1C)
                        )

                        if (uiState.isStreaming) {
                            OutlinedButton(
                                onClick = { viewModel.pauseFeed() },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.height(36.dp)
                            ) {
                                Text("Jeda", fontSize = 12.sp)
                            }
                        } else {
                            Button(
                                onClick = { viewModel.startFeed() },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.height(36.dp)
                            ) {
                                Text("Mulai", fontSize = 12.sp)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(8.dp))

                    // Tombol Uji Fitur Bonus Praktikum
                    Text(
                        text = "Uji Fitur Bonus:",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { viewModel.triggerSimulatedFlowError() },
                            modifier = Modifier.weight(1f).height(34.dp),
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("Uji .catch Flow", fontSize = 11.sp)
                        }

                        OutlinedButton(
                            onClick = { viewModel.openArticleDetail("ERROR-DEMO", simulateFailure = true) },
                            modifier = Modifier.weight(1f).height(34.dp),
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("Uji Error Coroutine", fontSize = 11.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ---------------------------------------------------------
            // 2. Filter Kategori (Kriteria 2: Operator .filter)
            // ---------------------------------------------------------
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                NewsCategory.entries.forEach { category ->
                    val isSelected = uiState.selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.selectCategory(category) },
                        label = {
                            Text(category.displayName, fontSize = 12.sp)
                        }
                    )
                }
            }

            // Pesan log sederhana (dari operator onEach)
            Text(
                text = uiState.recentLogMessage,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            // Alert jika terjadi coroutine error
            AnimatedVisibility(visible = uiState.errorMessage != null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .clickable { viewModel.dismissError() }
                ) {
                    Text(
                        text = "Error: ${uiState.errorMessage} (klik untuk tutup)",
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            // ---------------------------------------------------------
            // 3. Daftar Berita (LazyColumn: Kriteria 1, 2, 3)
            // ---------------------------------------------------------
            if (uiState.articles.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (uiState.isStreaming) "Menunggu data berita masuk..." else "Streaming dijeda.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 13.sp
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    items(uiState.articles, key = { it.id }) { article ->
                        SimpleNewsItemCard(
                            article = article,
                            onReadClick = { viewModel.openArticleDetail(article.id) }
                        )
                    }
                }
            }
        }
    }

    // Modal saat mengambil detail secara asinkron
    if (uiState.isDetailLoading) {
        AlertDialog(
            onDismissRequest = {},
            confirmButton = {},
            title = { Text("Memuat Detail...", fontSize = 15.sp) },
            text = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    Text("Mengambil detail via async/await...", fontSize = 12.sp)
                }
            }
        )
    }

    // Modal Detail Berita (Kriteria 5)
    uiState.selectedArticleDetail?.let { detail ->
        SimpleDetailDialog(
            detail = detail,
            onDismiss = { viewModel.dismissDetail() }
        )
    }
}

/**
 * Kartu berita bergaya standar dan fungsional.
 */
@Composable
fun SimpleNewsItemCard(
    article: NewsUiModel,
    onReadClick: () -> Unit
) {
    val cardColor = if (article.isErrorFallback) {
        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
    } else {
        MaterialTheme.colorScheme.surface
    }

    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.outlinedCardColors(containerColor = cardColor)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Header kartu: Kategori dan waktu
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = article.category.displayName,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = article.displayTime,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Judul
            Text(
                text = article.headline,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (article.isRead) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f) else MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Ringkasan
            Text(
                text = article.summarySnippet,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Footer kartu
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (article.isRead) "Status: Sudah dibaca" else "Status: Belum dibaca",
                    fontSize = 11.sp,
                    color = if (article.isRead) Color(0xFF2E7D32) else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (article.isRead) FontWeight.Medium else FontWeight.Normal
                )

                if (!article.isErrorFallback) {
                    TextButton(
                        onClick = onReadClick,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text("Baca Detail", fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

/**
 * Dialog standar untuk menampilkan isi detail artikel.
 */
@Composable
fun SimpleDetailDialog(
    detail: NewsDetail,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Tutup")
            }
        },
        title = {
            Text(detail.headline, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Waktu eksekusi async: ${detail.fetchDurationMs} ms (paralel)",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )

                HorizontalDivider()

                Text(
                    text = detail.fullBody,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )

                HorizontalDivider()

                Text(
                    text = "Sentimen: ${detail.sentiment} | Pembaca: ${detail.viewCount}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Topik: ${detail.relatedTopics.joinToString(", ")}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    )
}
