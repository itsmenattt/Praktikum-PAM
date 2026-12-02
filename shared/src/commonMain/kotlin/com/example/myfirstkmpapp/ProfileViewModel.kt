package com.example.myfirstkmpapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** ViewModel pengelola state profil, mode edit berbasis state hoisting, dan preferensi dark mode. */
class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun setDarkMode(enabled: Boolean) {
        _uiState.update { it.copy(isDarkMode = enabled) }
    }

    fun toggleDetails() {
        _uiState.update { it.copy(isDetailsExpanded = !it.isDetailsExpanded) }
    }

    fun sendContactMessage() {
        _uiState.update {
            it.copy(contactStatusMessage = "Pesan siap dikirim ke ${it.email}!")
        }
    }

    fun startEditing() {
        _uiState.update {
            it.copy(
                isEditing = true,
                contactStatusMessage = null,
                editName = it.name,
                editRole = it.role,
                editBio = it.bio,
                editEmail = it.email,
                editPhone = it.phone,
                editLocation = it.location,
            )
        }
    }

    fun cancelEditing() {
        _uiState.update { it.copy(isEditing = false) }
    }

    fun updateEditName(value: String) {
        _uiState.update { it.copy(editName = value) }
    }

    fun updateEditRole(value: String) {
        _uiState.update { it.copy(editRole = value) }
    }

    fun updateEditBio(value: String) {
        _uiState.update { it.copy(editBio = value) }
    }

    fun updateEditEmail(value: String) {
        _uiState.update { it.copy(editEmail = value) }
    }

    fun updateEditPhone(value: String) {
        _uiState.update { it.copy(editPhone = value) }
    }

    fun updateEditLocation(value: String) {
        _uiState.update { it.copy(editLocation = value) }
    }

    fun saveProfile() {
        val current = _uiState.value
        if (!current.canSave) return
        _uiState.update {
            it.copy(
                name = it.editName.trim(),
                role = it.editRole.trim(),
                bio = it.editBio.trim(),
                email = it.editEmail.trim(),
                phone = it.editPhone.trim(),
                location = it.editLocation.trim(),
                isEditing = false,
                contactStatusMessage = "Profil berhasil diperbarui!",
            )
        }
    }
}
