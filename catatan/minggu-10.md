# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya menerapkan `AsetFactory.buat()` untuk membentuk Ruang, Laptop, dan AlatLab berdasarkan jenis beserta atribut khasnya. Saya juga menyelesaikan `LayananDenda` agar menerima `AturanDenda` lewat konstruktor dan meneruskan perhitungan ke strategi tersebut. Saya menambahkan enam tes buatan sendiri; bersama dua tes minggu sebelumnya, folder mahasiswa kini memiliki delapan tes.

## Keputusan desain
Factory memvalidasi jumlah atribut sebelum membuat objek dan menyamakan masukan salah, termasuk angka dan tingkat risiko yang tidak dikenal, menjadi `IllegalArgumentException`. `LayananDenda` menyimpan strategi sebagai field final dan menolak strategi null. Tes batas waktu mengikuti A-09: rentang peminjaman setengah terbuka, jadi peminjaman yang mulai tepat saat peminjaman sebelumnya selesai tidak bentrok.

## Kendala
Tipe atribut khas tiap aset berbeda, sehingga factory perlu memeriksa jumlah dan mengonversi kapasitas serta tingkat risiko sebelum meneruskan nilai ke konstruktor model. Saya menangani validasi konversi pada satu titik agar pemanggil factory mendapat jenis exception yang konsisten.

## Penggunaan AI
- Alat yang dipakai: OpenAI Codex
- Bagian yang dibantu AI: implementasi `AsetFactory.buat()`, `LayananDenda`, tes factory dan strategy, serta penyusunan catatan minggu ini.
- Prompt utama: “kerjakan minggu 10”
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada perubahan yang saya tolak; keputusan batas waktu mengikuti A-09 yang sudah tercatat di `docs/asumsi.md`.
- Satu hal yang saya pahami lebih baik sekarang: Strategy membuat perilaku denda bisa diganti lewat konstruktor tanpa mengubah layanan yang memakai perilaku tersebut.
