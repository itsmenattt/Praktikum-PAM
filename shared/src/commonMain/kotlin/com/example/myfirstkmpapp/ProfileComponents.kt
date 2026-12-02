package com.example.myfirstkmpapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Reusable Composable 1: ProfileHeader
 * Menampilkan foto profil melingkar (circular), nama, dan status badge menggunakan Box.
 * Menerapkan: Box, Image, Column, Text, Modifiers (size, clip, border, background).
 */
@Composable
fun ProfileHeader(
    avatarPainter: Painter,
    name: String,
    role: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Box digunakan untuk menumpuk elemen avatar dan badge status online
        Box(
            modifier = Modifier.size(108.dp),
            contentAlignment = Alignment.Center
        ) {
            // Foto profil berbentuk lingkaran (circular) dengan border
            Image(
                painter = avatarPainter,
                contentDescription = "Foto Profil $name",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .border(3.dp, MaterialTheme.colorScheme.primary, CircleShape)
            )

            // Indikator status aktif di sudut kanan bawah
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .align(Alignment.BottomEnd)
                    .offset(x = (-4).dp, y = (-4).dp)
                    .background(Color(0xFF22C55E), CircleShape)
                    .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Nama Mahasiswa
        Text(
            text = name,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Program Studi / Role
        Text(
            text = role,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Medium
        )
    }
}

/**
 * Reusable Composable 2: InfoItem
 * Menampilkan item informasi profil (Email, Telepon, Lokasi, dsb.) secara modular.
 * Menerapkan: Row, Box (container icon), Column (label & value), Text, Icon.
 */
@Composable
fun InfoItem(
    iconPainter: Painter,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Container icon dengan warna lembut dari colorScheme
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = iconPainter,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Label dan Nilai Informasi
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = label,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.outline,
                fontWeight = FontWeight.Normal
            )
            Text(
                text = value,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

/**
 * Reusable Composable 3: ProfileCard
 * Container Card ber-elevasi untuk membungkus konten agar terstruktur dan rapi.
 * Menerapkan: Card, CardDefaults, Column, Modifier (padding, shape, fillMaxWidth).
 */
@Composable
fun ProfileCard(
    modifier: Modifier = Modifier,
    title: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            if (title != null) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
            content()
        }
    }
}

/**
 * Reusable Composable 4 (Tugas 4): ProfileControlBar
 * Bar kontrol stateless untuk mengubah mode gelap dan membuka form edit profil.
 */
@Composable
fun ProfileControlBar(
    isDarkMode: Boolean,
    isEditing: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Switch(
                checked = isDarkMode,
                onCheckedChange = onDarkModeChange
            )
            Text(
                text = if (isDarkMode) "Mode Gelap" else "Mode Terang",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        OutlinedButton(
            onClick = onEditClick,
            enabled = !isEditing,
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(if (isEditing) "Sedang Mengedit" else "Edit Profil")
        }
    }
}

/**
 * Reusable Composable 5 (Tugas 4): ProfileInputField
 * Kolom input stateless dengan state hoisting (value turun, onValueChange naik).
 */
@Composable
fun ProfileInputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    errorMessage: String? = null,
    singleLine: Boolean = true,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = errorMessage != null,
        supportingText = errorMessage?.let { { Text(it) } },
        singleLine = singleLine,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    )
}

/**
 * Form edit profil berbasis state hoisting sepenuhnya, tanpa state lokal di dalamnya.
 */
@Composable
fun EditProfileSection(
    name: String,
    role: String,
    bio: String,
    email: String,
    phone: String,
    location: String,
    nameError: String?,
    emailError: String?,
    canSave: Boolean,
    onNameChange: (String) -> Unit,
    onRoleChange: (String) -> Unit,
    onBioChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onLocationChange: (String) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    ProfileCard(title = "Edit Profil", modifier = modifier) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            ProfileInputField(
                value = name,
                onValueChange = onNameChange,
                label = "Nama Lengkap",
                errorMessage = nameError
            )
            ProfileInputField(
                value = role,
                onValueChange = onRoleChange,
                label = "Peran / Program Studi"
            )
            ProfileInputField(
                value = bio,
                onValueChange = onBioChange,
                label = "Tentang Saya",
                singleLine = false
            )
            ProfileInputField(
                value = email,
                onValueChange = onEmailChange,
                label = "Email Kampus",
                errorMessage = emailError
            )
            ProfileInputField(
                value = phone,
                onValueChange = onPhoneChange,
                label = "Nomor Telepon"
            )
            ProfileInputField(
                value = location,
                onValueChange = onLocationChange,
                label = "Lokasi Domisili"
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Batal")
                }
                Button(
                    onClick = onSave,
                    enabled = canSave,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Simpan")
                }
            }
        }
    }
}
