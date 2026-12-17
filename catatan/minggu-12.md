# Catatan Minggu 12: REST API Dasar dengan Spring Boot

## Yang saya kerjakan
Saya menghubungkan endpoint aset dengan `AsetService` untuk membuat, melihat daftar, mencari, dan menghapus aset. Service memetakan atribut permintaan menurut jenis aset, membuat objek menggunakan `AsetFactory`, lalu menyimpan atau membaca aset melalui repository.

## Keputusan desain
Controller hanya mengatur respons HTTP: pembuatan mengembalikan 201 dan penghapusan yang berhasil mengembalikan 204. Pemetaan atribut jenis aset berada di service; atribut yang tidak digunakan untuk jenis tersebut tidak diteruskan ke factory. Aset yang tidak ditemukan saat dicari atau dihapus menghasilkan `AsetTidakDitemukanException`.

## Kendala
Atribut khas setiap jenis aset berbeda, sedangkan factory menerima atribut sebagai teks. Saya mengikuti urutan parameter factory yang sudah didokumentasikan dan mengubah kapasitas ruang menjadi teks sebelum memanggilnya.

## Penggunaan AI
- Alat yang dipakai: OpenAI Codex
- Bagian yang dibantu AI: implementasi `AsetService`, `AsetController`, dan penyusunan catatan minggu 12.
- Prompt utama: “kerjakan minggu-12”
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Pemetaan atribut dipusatkan di service sesuai pembagian tugas antara controller dan service pada spesifikasi.
- Satu hal yang saya pahami lebih baik sekarang: controller dapat menangani status HTTP sementara service menjalankan alur aplikasi dan menggunakan repository.
