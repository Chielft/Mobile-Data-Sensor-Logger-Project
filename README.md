# Sensor Data Logger (Proyek UAS)

**Sensor Data Logger** adalah aplikasi Android yang dirancang untuk memantau dan mencatat intensitas cahaya di sekitar secara real-time menggunakan sensor **Ambient Light**. Aplikasi ini dibangun menggunakan standar pengembangan Android modern untuk memenuhi tugas besar UAS.

## 🚀 Fitur Utama
- **Real-time Monitoring:** Membaca data intensitas cahaya (Lux) secara langsung dari sensor perangkat.
- **Local Storage:** Menyimpan hasil pembacaan sensor ke database lokal menggunakan **Room Database**.
- **Data History:** Menampilkan riwayat data yang telah disimpan dalam daftar yang rapi menggunakan **RecyclerView**.
- **Modern UI:** Antarmuka pengguna berbasis **Material Design 3**.
- **Navigation:** Navigasi antar halaman yang mudah (Home, Sensor, Riwayat, Anggota Kelompok).

## 🛠️ Tech Stack
- **Bahasa:** [Kotlin](https://kotlinlang.org/)
- **Arsitektur:** MVVM (Model-View-ViewModel)
- **Database:** Room Database
- **UI Framework:** Material Design 3 & ViewBinding
- **Build System:** Gradle Kotlin DSL
- **Library Lain:** LiveData, ViewModel, Coroutines

## 📂 Struktur Proyek
```text
app/
├── src/main/java/com/example/myapplication/
│   ├── database/    # Room Database, Entity, dan DAO
│   ├── repository/  # Abstraksi sumber data
│   ├── viewmodel/   # Logika bisnis dan manajemen state UI
│   ├── ui/          # Komponen UI (Activity & Adapter)
│   │   ├── home/    # Halaman Utama
│   │   ├── sensor/  # Halaman Pembacaan Sensor
│   │   ├── history/ # Halaman Riwayat Data
│   │   └── members/ # Halaman Daftar Anggota
│   └── MainActivity.kt
└── src/main/res/    # Resources (Layout, Drawable, Values)
```

## ⚙️ Cara Menjalankan Proyek
1. Clone repository ini atau download file zip.
2. Buka folder proyek menggunakan **Android Studio (Ladybug atau versi terbaru)**.
3. Tunggu proses **Gradle Sync** selesai.
4. Hubungkan perangkat Android fisik (disarankan karena emulator mungkin tidak memiliki sensor cahaya).
5. Klik tombol **Run** di Android Studio.

## 📱 Cara Penggunaan
1. Pada halaman utama, pilih **"Mulai Logging Sensor"**.
2. Anda akan melihat nilai intensitas cahaya (lx) berubah sesuai kondisi cahaya di sekitar hp.
3. Klik **"Simpan Data"** untuk merekam nilai tersebut ke database.
4. Kembali ke halaman utama dan pilih **"Riwayat Data"** untuk melihat semua rekaman yang tersimpan.

## 👥 Anggota Kelompok
- **Komang Santika Juliartha** - 240040045
- **I Gusti Ngurah Arya Phalguna Abhimantra Putra** - 240040032

---
*Proyek ini dikembangkan untuk tujuan akademik (UAS).*
