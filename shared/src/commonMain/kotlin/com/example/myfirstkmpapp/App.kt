package com.example.myfirstkmpapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource

import myfirstkmpapp.shared.generated.resources.*

/**
 * Aplikasi "My Profile App" - Tugas Praktikum Minggu 3
 * Mengimplementasikan:
 * 1. Halaman Profil (Header Foto Circular & Nama, Bio, List Info Kontak)
 * 2. 3 Reusable Composables: ProfileHeader, InfoItem, ProfileCard
 * 3. Layout: Column, Row, Box
 * 4. UI Components: Card, Text, Button, OutlinedButton, Image, Icon, Divider
 * 5. Bonus (+10%): Animasi AnimatedVisibility untuk detail interaktif
 */
@Composable
@Preview
fun App() {
    MaterialTheme {
        // State interaktivitas tombol toggle detail (Bonus animasi) dan pesan kontak
        var isDetailsExpanded by remember { mutableStateOf(false) }
        var contactStatusMessage by remember { mutableStateOf<String?>(null) }
        val scrollState = rememberScrollState()

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .safeContentPadding()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 1. Header Profil (Reusable Composable 1)
                ProfileHeader(
                    avatarPainter = painterResource(Res.drawable.avatar_profile),
                    name = "Nadiantshva",
                    role = "Mahasiswa Teknik Informatika - ITERA"
                )

                // 2. Card Bio / Deskripsi Singkat (Reusable Composable 3)
                ProfileCard(title = "Tentang Saya") {
                    Text(
                        text = "Mahasiswa Teknik Informatika di Institut Teknologi Sumatera (ITERA). Tertarik pada Software Engineering dan saat ini sedang mempelajari Mobile App Development menggunakan Compose Multiplatform.",
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Start
                    )
                }

                // 3. Card Daftar Informasi Kontak (Reusable Composable 3 & 2)
                ProfileCard(title = "Informasi Kontak") {
                    InfoItem(
                        iconPainter = painterResource(Res.drawable.ic_email),
                        label = "Email Kampus",
                        value = "nadia.123140060@student.itera.ac.id"
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    )
                    InfoItem(
                        iconPainter = painterResource(Res.drawable.ic_phone),
                        label = "Nomor Telepon",
                        value = "+62 812-3456-7890"
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    )
                    InfoItem(
                        iconPainter = painterResource(Res.drawable.ic_location),
                        label = "Lokasi Domisili",
                        value = "Lampung Selatan, Indonesia"
                    )
                }

                // 4. Tombol Aksi (Row, Button & OutlinedButton)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Tombol Hubungi Saya
                    Button(
                        onClick = {
                            contactStatusMessage = "Pesan siap dikirim ke nadia.123140060@student.itera.ac.id!"
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Hubungi Saya")
                    }

                    // Tombol Toggle Animasi (Bonus +10%)
                    OutlinedButton(
                        onClick = { isDetailsExpanded = !isDetailsExpanded },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(if (isDetailsExpanded) "Tutup Detail" else "Lihat Detail")
                    }
                }

                // Notifikasi feedback singkat saat tombol hubungi ditekan
                if (contactStatusMessage != null) {
                    Text(
                        text = contactStatusMessage!!,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                }

                // 5. BONUS: Animasi interaktif menggunakan AnimatedVisibility (+10%)
                AnimatedVisibility(
                    visible = isDetailsExpanded,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    ProfileCard(title = "Detail Akademik & Keahlian") {
                        InfoItem(
                            iconPainter = painterResource(Res.drawable.ic_school),
                            label = "Institusi & Program Studi",
                            value = "S1 Teknik Informatika, Institut Teknologi Sumatera"
                        )
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 4.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        )
                        InfoItem(
                            iconPainter = painterResource(Res.drawable.ic_code),
                            label = "Fokus & Minat Belajar",
                            value = "Kotlin Multiplatform, Jetpack Compose, Android"
                        )
                    }
                }
            }
        }
    }
}