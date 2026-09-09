# Tugas 1 Praktikum Pengembangan Aplikasi Mobile (PAM)
## Kotlin Multiplatform (KMP) & Compose Multiplatform

Repositori ini berisi implementasi proyek **Tugas Minggu 1: Setup Environment & Hello World Multiplatform** untuk mata kuliah Praktikum Pengembangan Aplikasi Mobile, Program Studi Teknik Informatika, Institut Teknologi Sumatera (ITERA).

---

## 👤 Identitas Mahasiswa

- **Nama**: Nadia Anatashiva
- **NIM**: 123140060
- **Program Studi**: Teknik Informatika
- **Institusi**: Institut Teknologi Sumatera (ITERA)

---

## 📱 Deskripsi Proyek

Aplikasi ini dibangun menggunakan **Kotlin Multiplatform (KMP)** dengan UI deklaratif berbasis **Compose Multiplatform**. Aplikasi ini menargetkan platform **Android** dan **Desktop (JVM)** dengan satu basis kode bersama (*shared codebase*).

### Modifikasi yang Dilakukan:
1. **Salam Personal**: Menampilkan teks `"Halo, Nadia Anatashiva!"`.
2. **Identitas NIM**: Menampilkan `"NIM: 123140060"` di bawah nama.
3. **Deteksi Platform**: Menampilkan nama platform yang sedang aktif (`Desktop JVM` atau `Android SDK`) secara dinamis memanfaatkan pattern *expect/actual* KMP.
4. **Desain UI Interaktif**: Menggunakan Material Design 3 dengan tombol interaktif untuk menampilkan/menyembunyikan informasi platform.

---

## 📸 Tangkapan Layar (Screenshot)

> Aplikasi berhasil dijalankan pada **2 Platform** (Desktop JVM & Android) untuk memenuhi kriteria nilai bonus (+10%).

### 💻 1. Desktop (JVM)
![Desktop App](screenshots/tampilan_desktop.png)

### 📱 2. Android
<img src="screenshots/tampilan_android.png" alt="Android App" width="350" />

---

## 🚀 Cara Menjalankan Proyek

### Prasyarat:
- **JDK**: Versi 17 atau 21 (direkomendasikan JBR dari Android Studio)
- **Android Studio**: Versi terbaru dengan plugin *Kotlin Multiplatform*

### 1. Menjalankan Desktop App
Jalankan perintah berikut di terminal:
```bash
./gradlew :desktopApp:run
```

### 2. Menjalankan Android App
1. Buka proyek ini di **Android Studio**.
2. Pastikan emulator Android atau perangkat fisik Android sudah terhubung dengan mode USB Debugging aktif.
3. Pilih konfigurasi run `androidApp` di toolbar atas.
4. Klik tombol **Run ▶** (atau gunakan `./gradlew :androidApp:installDebug`).

---

## 📂 Struktur Proyek

```text
MyFirstKMPApp/
├── androidApp/          # Kode dan konfigurasi spesifik platform Android
├── desktopApp/          # Kode launcher spesifik platform Desktop (JVM)
├── iosApp/              # Kode entry point untuk iOS (SwiftUI)
├── shared/              # Shared module (kode yang dipakai bersama)
│   └── src/
│       ├── commonMain/  # Logika & Compose UI utama (App.kt, dll.)
│       ├── androidMain/ # Implementasi actual platform Android
│       ├── jvmMain/     # Implementasi actual platform Desktop (JVM)
│       └── iosMain/     # Implementasi actual platform iOS
├── screenshots/         # Dokumentasi tangkapan layar aplikasi
└── README.md            # Dokumentasi proyek
```