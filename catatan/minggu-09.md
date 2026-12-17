# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya menelaah aturan perpindahan status, validasi pengajuan, dan exception domain untuk minggu ke-09. Saya mencatat alur yang perlu diterapkan pada `Peminjaman.ubahStatus()` dan `JadwalPeminjaman.ajukan()`, termasuk menjaga jadwal dan status tetap konsisten ketika validasi gagal. Implementasi kode minggu ke-09 masih perlu diselesaikan.

## Keputusan desain
Perpindahan status mengikuti daftar pada `docs/aturan-bisnis.md`; status hanya berubah setelah transisi dinyatakan sah. Untuk aturan ambigu terkait jadwal dan kuota, saya memilih hanya peminjaman aktif yang berstatus DISETUJUI atau DIPINJAM yang menempati jadwal, sedangkan DIAJUKAN tidak dihitung dalam kuota laptop. Pengajuan yang ditolak atau dibatalkan tidak menahan jadwal. Keputusan ini perlu dicatat beserta tes mahasiswa sebelum perilakunya dianggap selesai.

## Kendala
Validasi bentrok dan kuota harus gagal tanpa mengubah jadwal. Selain itu, pemeriksaan kuota perlu membatasi hitungan pada laptop, peminjam yang sama, dan status DISETUJUI atau DIPINJAM. Saat catatan ini dibuat, implementasi dan tes untuk memastikan aturan tersebut masih belum lengkap.

## Penggunaan AI
- Alat yang dipakai: OpenAI Codex
- Bagian yang dibantu AI: menelaah panduan, aturan bisnis, dan status implementasi untuk menyusun catatan minggu ke-09.
- Prompt utama: “kerjakan catatan minggu ke-09”
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Catatan tidak menyatakan implementasi atau tes sudah selesai karena berkas kode minggu ke-09 masih berisi TODO.
- Satu hal yang saya pahami lebih baik sekarang: validasi perlu dilakukan sebelum mutasi agar kegagalan tidak meninggalkan status atau jadwal dalam keadaan setengah berubah.
