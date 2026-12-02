package com.example.myfirstkmpapp

/** Representasi state halaman profil dan mode penyuntingan berbasis MVVM. */
data class ProfileUiState(
    val name: String = "Nadiantshva",
    val role: String = "Mahasiswa Teknik Informatika - ITERA",
    val bio: String = "Mahasiswa Teknik Informatika di Institut Teknologi Sumatera (ITERA). Tertarik pada Software Engineering dan saat ini sedang mempelajari Mobile App Development menggunakan Compose Multiplatform.",
    val email: String = "nadia.123140060@student.itera.ac.id",
    val phone: String = "+62 812-3456-7890",
    val location: String = "Lampung Selatan, Indonesia",
    val isDarkMode: Boolean = false,
    val isDetailsExpanded: Boolean = false,
    val contactStatusMessage: String? = null,
    val isEditing: Boolean = false,
    val editName: String = "",
    val editRole: String = "",
    val editBio: String = "",
    val editEmail: String = "",
    val editPhone: String = "",
    val editLocation: String = "",
) {
    val nameError: String?
        get() = if (isEditing && editName.trim().length < 2) "Nama minimal 2 karakter" else null

    val emailError: String?
        get() = if (isEditing && !editEmail.contains("@")) "Email harus mengandung '@'" else null

    val canSave: Boolean
        get() = editName.trim().length >= 2 &&
            editRole.isNotBlank() &&
            editBio.isNotBlank() &&
            editEmail.contains("@") &&
            editLocation.isNotBlank()
}
