package com.example.myfirstkmpapp

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ProfileViewModelTest {
    @Test
    fun toggleDarkModeMengubahStateDiViewModel() {
        val vm = ProfileViewModel()
        assertFalse(vm.uiState.value.isDarkMode)

        vm.setDarkMode(true)
        assertTrue(vm.uiState.value.isDarkMode)

        vm.setDarkMode(false)
        assertFalse(vm.uiState.value.isDarkMode)
    }

    @Test
    fun editProfilDenganStateHoistingMemvalidasiDanMenyimpanPerubahan() {
        val vm = ProfileViewModel()
        vm.startEditing()
        assertTrue(vm.uiState.value.isEditing)
        assertEquals("Nadiantshva", vm.uiState.value.editName)

        vm.updateEditName("N")
        assertNotNull(vm.uiState.value.nameError)
        assertFalse(vm.uiState.value.canSave)

        vm.updateEditName("Nadia Anatashiva")
        vm.updateEditEmail("bukan-email")
        assertNotNull(vm.uiState.value.emailError)
        assertFalse(vm.uiState.value.canSave)

        vm.updateEditEmail("nadia.baru@student.itera.ac.id")
        vm.updateEditLocation("Bandar Lampung, Indonesia")
        assertNull(vm.uiState.value.nameError)
        assertNull(vm.uiState.value.emailError)
        assertTrue(vm.uiState.value.canSave)

        vm.saveProfile()
        assertFalse(vm.uiState.value.isEditing)
        assertEquals("Nadia Anatashiva", vm.uiState.value.name)
        assertEquals("nadia.baru@student.itera.ac.id", vm.uiState.value.email)
        assertEquals("Bandar Lampung, Indonesia", vm.uiState.value.location)
    }

    @Test
    fun batalEditTidakMengubahDataProfilTersimpan() {
        val vm = ProfileViewModel()
        val namaAwal = vm.uiState.value.name

        vm.startEditing()
        vm.updateEditName("Nama Sementara")
        vm.cancelEditing()

        assertFalse(vm.uiState.value.isEditing)
        assertEquals(namaAwal, vm.uiState.value.name)
    }
}
