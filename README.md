# Tugas Praktikum 3 - My Profile App

**Mata Kuliah:** Pengembangan Aplikasi Mobile (IF25-22017)  
**Institut Teknologi Sumatera (ITERA)**

* **Nama:** Nadiantshva  
* **NIM:** 123140060  

---

## Deskripsi Singkat
Aplikasi "My Profile App" dibuat menggunakan Compose Multiplatform (KMP) untuk platform Android dan Desktop. Aplikasi ini menampilkan profil mahasiswa dengan tata letak komponen yang rapi, modular, dan memiliki fitur animasi interaktif.

---

## Screenshot Aplikasi (Desktop)

| Tampilan Awal | Tampilan Setelah Tombol Detail Diklik (Bonus Animasi) |
| :---: | :---: |
| <img src="docs/screenshots/profile_normal.png" width="300" alt="Tampilan Awal" /> | <img src="docs/screenshots/profile_expanded.png" width="300" alt="Tampilan Detail" /> |

---

## Fitur & Komponen yang Diterapkan

Sesuai dengan ketentuan tugas pada Pertemuan 3:

### 1. Halaman Profile
* **Header:** Foto profil melingkar (*circular*) dengan garis tepi (*border*), badge status aktif, dan nama.
* **Bio:** Deskripsi singkat mahasiswa pada kartu profil.
* **List Informasi Kontak:** Email kampus (`nadia.123140060@student.itera.ac.id`), nomor telepon, dan lokasi domisili.

### 2. Tiga Composable Functions yang Reusable
Dibuat pada file `ProfileComponents.kt`:
1. `ProfileHeader`: Komponen foto profil circular, nama, dan role.
2. `InfoItem`: Komponen baris informasi kontak (icon, label, dan value).
3. `ProfileCard`: Komponen pembungkus Card dengan elevasi dan padding.

### 3. Komponen Layout & UI yang Digunakan
* **Layout:** `Column` (susunan vertikal), `Row` (susunan horizontal info & tombol), dan `Box` (tumpukan foto profil dengan badge status serta latar icon).
* **UI Components:** `Card`, `Text`, `Button`, `OutlinedButton`, `Image`, `Icon`, dan `HorizontalDivider`.
* **Modifiers:** `size`, `clip(CircleShape)`, `border`, `padding`, `fillMaxWidth`, dan `verticalScroll`.

### 4. Bonus (+10%): Animasi `AnimatedVisibility`
* Menerapkan `AnimatedVisibility` dengan efek transisi `fadeIn() + expandVertically()`.
* Saat tombol **"Lihat Detail"** ditekan, informasi akademik dan keahlian tambahan akan muncul secara halus, dan label tombol berganti menjadi **"Tutup Detail"**.
* Tombol **"Hubungi Saya"** memberikan feedback pesan konfirmasi pengiriman pesan.

---

## Cara Menjalankan

### Desktop
```bash
./gradlew :desktopApp:run
```

### Android
```bash
./gradlew :androidApp:installDebug
```
Atau build APK:
```bash
./gradlew :androidApp:assembleDebug
```