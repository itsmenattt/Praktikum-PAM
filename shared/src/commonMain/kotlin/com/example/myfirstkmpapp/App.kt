package com.example.myfirstkmpapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import myfirstkmpapp.shared.generated.resources.*
import org.jetbrains.compose.resources.painterResource

/**
 * Aplikasi "My Profile App" - Tugas Praktikum Minggu 4 (MVVM + State Hoisting + Dark Mode).
 */
@Composable
@Preview
fun App(viewModel: ProfileViewModel = viewModel { ProfileViewModel() }) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    val baseScheme = if (uiState.isDarkMode) darkColorScheme() else lightColorScheme()
    val backgroundColor by animateColorAsState(
        targetValue = if (uiState.isDarkMode) Color(0xFF0F172A) else Color(0xFFF8FAFC),
        animationSpec = tween(durationMillis = 350),
    )
    val surfaceColor by animateColorAsState(
        targetValue = if (uiState.isDarkMode) Color(0xFF1E293B) else Color(0xFFFFFFFF),
        animationSpec = tween(durationMillis = 350),
    )
    val onSurfaceColor by animateColorAsState(
        targetValue = if (uiState.isDarkMode) Color(0xFFF1F5F9) else Color(0xFF0F172A),
        animationSpec = tween(durationMillis = 350),
    )

    MaterialTheme(
        colorScheme = baseScheme.copy(
            background = backgroundColor,
            surface = surfaceColor,
            onBackground = onSurfaceColor,
            onSurface = onSurfaceColor,
        )
    ) {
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
                ProfileControlBar(
                    isDarkMode = uiState.isDarkMode,
                    isEditing = uiState.isEditing,
                    onDarkModeChange = viewModel::setDarkMode,
                    onEditClick = viewModel::startEditing
                )

                ProfileHeader(
                    avatarPainter = painterResource(Res.drawable.avatar_profile),
                    name = uiState.name,
                    role = uiState.role
                )

                AnimatedVisibility(
                    visible = uiState.isEditing,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    EditProfileSection(
                        name = uiState.editName,
                        role = uiState.editRole,
                        bio = uiState.editBio,
                        email = uiState.editEmail,
                        phone = uiState.editPhone,
                        location = uiState.editLocation,
                        nameError = uiState.nameError,
                        emailError = uiState.emailError,
                        canSave = uiState.canSave,
                        onNameChange = viewModel::updateEditName,
                        onRoleChange = viewModel::updateEditRole,
                        onBioChange = viewModel::updateEditBio,
                        onEmailChange = viewModel::updateEditEmail,
                        onPhoneChange = viewModel::updateEditPhone,
                        onLocationChange = viewModel::updateEditLocation,
                        onSave = viewModel::saveProfile,
                        onCancel = viewModel::cancelEditing
                    )
                }

                ProfileCard(title = "Tentang Saya") {
                    Text(
                        text = uiState.bio,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Start
                    )
                }

                ProfileCard(title = "Informasi Kontak") {
                    InfoItem(
                        iconPainter = painterResource(Res.drawable.ic_email),
                        label = "Email Kampus",
                        value = uiState.email
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    )
                    InfoItem(
                        iconPainter = painterResource(Res.drawable.ic_phone),
                        label = "Nomor Telepon",
                        value = uiState.phone
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    )
                    InfoItem(
                        iconPainter = painterResource(Res.drawable.ic_location),
                        label = "Lokasi Domisili",
                        value = uiState.location
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = viewModel::sendContactMessage,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Hubungi Saya")
                    }

                    OutlinedButton(
                        onClick = viewModel::toggleDetails,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(if (uiState.isDetailsExpanded) "Tutup Detail" else "Lihat Detail")
                    }
                }

                uiState.contactStatusMessage?.let { statusMessage ->
                    Text(
                        text = statusMessage,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                }

                AnimatedVisibility(
                    visible = uiState.isDetailsExpanded,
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
