# Tugas Praktikum Pertemuan 3: Compose Multiplatform Basics - "My Profile App"

Aplikasi profil diri sederhana (**"My Profile App"**) yang dibangun menggunakan **Compose Multiplatform** dengan target Android dan Desktop, memenuhi seluruh kriteria Tugas Praktikum Minggu 3 mata kuliah **Pengembangan Aplikasi Mobile (IF25-22017) - Institut Teknologi Sumatera (ITERA)**, termasuk implementasi fitur **Bonus (+10%)**.

---

## 📸 Tangkapan Layar (Screenshots)

| Tampilan Utama (Default) | Tampilan Bonus Animasi (`AnimatedVisibility`) |
| :---: | :---: |
| <img src="docs/screenshots/profile_normal.png" width="300" alt="Tampilan Utama Profil" /> | <img src="docs/screenshots/profile_expanded.png" width="300" alt="Tampilan Detail Animasi" /> |

---

## 📋 Pemenuhan Kriteria Tugas

### 1. Halaman Profile
- **Header Profil**: Menampilkan foto profil berbentuk melingkar (*circular*) ber-border rapi, nama mahasiswa, program studi, dan indikator status aktif (menggunakan `Box` + `CircleShape`).
- **Bio / Deskripsi Singkat**: Bagian perkenalan singkat yang dikemas dalam `Card` ber-elevasi.
- **Daftar Informasi Kontak**: Menampilkan daftar kontak (Email Kampus, Nomor Telepon, Lokasi Domisili) dengan ikon dan divider pemisah.

### 2. Tiga Reusable Composable Functions (Modular)
Terletak pada file [`ProfileComponents.kt`](shared/src/commonMain/kotlin/com/example/myfirstkmpapp/ProfileComponents.kt):
1. **`ProfileHeader`**: Menerima parameter `avatarPainter`, `name`, `role`, dan `modifier`. Menggabungkan `Box`, `Image`, `Column`, dan `Text` dengan styling circular avatar dan status badge.
2. **`InfoItem`**: Menerima parameter `iconPainter`, `label`, `value`, dan `modifier`. Menampilkan baris informasi modular dengan wadah ikon berbasis `Box`, `Row`, dan `Column`.
3. **`ProfileCard`**: Container card modular dengan elevasi, padding, dan sudut membulat (`RoundedCornerShape(16.dp)`), menerima slot konten `@Composable ColumnScope.() -> Unit` dan judul opsional.

### 3. Komponen Layout & UI yang Digunakan
- **Layout Dasar**:
  - `Column`: Menata alur layar utama secara vertikal dan isi konten di dalam setiap kartu.
  - `Row`: Menata baris informasi kontak (icon + label & value) serta deretan tombol aksi.
  - `Box`: Menumpuk elemen foto profil dan status indicator badge, serta sebagai background container icon.
- **Komponen UI**:
  - `Card`: Mengelompokkan bagian profil dengan elevasi lembut (`CardDefaults.cardElevation`).
  - `Text`: Menampilkan nama, bio, label, nilai data, dan teks tombol dengan hirarki tipografi yang jelas.
  - `Button` & `OutlinedButton`: Tombol interaktif "Hubungi Saya" (memberikan feedback pesan) dan "Lihat Detail" (toggle animasi).
  - `Image` & `Icon`: Menampilkan ilustrasi foto profil dan vector icon murni (`ic_email`, `ic_phone`, `ic_location`, `ic_school`, `ic_code`).
  - `HorizontalDivider`: Garis pemisah antar baris informasi kontak.

### 🌟 4. Fitur Bonus (+10%): Implementasi Animasi (`AnimatedVisibility`)
- Menggunakan `AnimatedVisibility` dengan transisi `fadeIn() + expandVertically()` saat muncul dan `fadeOut() + shrinkVertically()` saat ditutup.
- Saat tombol **"Lihat Detail"** ditekan, card **"Detail Akademik & Keahlian"** akan muncul dengan animasi transisi yang mulus, dan teks tombol berubah menjadi **"Tutup Detail"**.

---

## 🛠️ Cara Menjalankan Aplikasi

### Menjalankan di Desktop (JVM)
```bash
./gradlew :desktopApp:run
```

### Menjalankan di Android
Hubungkan perangkat Android / emulator, lalu jalankan:
```bash
./gradlew :androidApp:installDebug
```
Atau build APK debug:
```bash
./gradlew :androidApp:assembleDebug
```

### Menjalankan Unit Tests
```bash
./gradlew :shared:jvmTest
```