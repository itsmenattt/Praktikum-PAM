# My Profile App (Tugas Praktikum Minggu 3 & 4)

**Mata Kuliah:** Pengembangan Aplikasi Mobile (IF25-22017)  
**Institut Teknologi Sumatera (ITERA)**

* **Nama:** Nadiantshva  
* **NIM:** 123140060  

---

## Pembaruan Tugas Praktikum Minggu 4 (MVVM & State Hoisting)

1. **`ProfileUiState` & `ProfileViewModel`** ([ProfileUiState.kt](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/ProfileUiState.kt), [ProfileViewModel.kt](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/ProfileViewModel.kt)):
   * Menyimpan seluruh data profil (`name`, `role`, `bio`, `email`, `phone`, `location`), status mode edit, status pesan kontak, dan preferensi **`isDarkMode`** menggunakan `_uiState: MutableStateFlow<ProfileUiState>` dan `uiState: StateFlow<ProfileUiState>`.
   * Menyediakan properti turunan (`nameError`, `emailError`, `canSave`) sebagai prinsip *minimal derived state*.
2. **Edit Profil dengan State Hoisting** ([ProfileComponents.kt](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/ProfileComponents.kt), [App.kt](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/App.kt)):
   * Komponen `ProfileControlBar`, `ProfileInputField`, dan `EditProfileSection` bersifat **stateless**: nilai turun lewat parameter dan perubahan dikirim ke `ProfileViewModel` lewat lambda (`onNameChange`, `onSave`, `onCancel`).
3. **Dark Mode Berbasis ViewModel dengan Animasi Transisi Warna**:
   * Toggle `Switch` mengubah `isDarkMode` di `ProfileViewModel` dan memicu perubahan `MaterialTheme` disertai transisi `animateColorAsState`.
4. **Unit Test** ([ProfileViewModelTest.kt](shared/src/commonTest/kotlin/com/example/myfirstkmpapp/ProfileViewModelTest.kt)): menguji toggle dark mode, validasi input edit, penyimpanan profil, dan pembatalan edit.

---

## Screenshot Aplikasi

| Mode Terang | Mode Gelap (ViewModel) | Edit Profil (State Hoisting) |
| :---: | :---: | :---: |
| <img src="docs/screenshots/profile_t4_light.png" width="240" alt="Mode Terang" /> | <img src="docs/screenshots/profile_t4_dark.png" width="240" alt="Mode Gelap" /> | <img src="docs/screenshots/profile_t4_edit.png" width="240" alt="Edit Profil" /> |

### Screenshot Desktop (Tugas 3)
| Tampilan Awal | Detail Interaktif (`AnimatedVisibility`) |
| :---: | :---: |
| <img src="docs/screenshots/profile_normal.png" width="280" alt="Tampilan Awal" /> | <img src="docs/screenshots/profile_expanded.png" width="280" alt="Tampilan Detail" /> |

---

## Cara Menjalankan & Menguji

* Desktop: `./gradlew :desktopApp:run`
* Android (pasang APK): `./gradlew :androidApp:installDebug`
* Android (build APK): `./gradlew :androidApp:assembleDebug`
* Unit Test: `./gradlew :shared:jvmTest :shared:testAndroidHostTest`
