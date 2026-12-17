# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya menerapkan validasi transisi status pada `Peminjaman.ubahStatus()` dan validasi bentrok serta kuota laptop pada `JadwalPeminjaman.ajukan()`. Kegagalan validasi terjadi sebelum jadwal berubah. Pesan exception sekarang menyebut status asal dan tujuan, kode aset yang bentrok, atau id peminjam beserta kuota.

## Keputusan desain
Perpindahan status mengikuti `docs/aturan-bisnis.md`; status hanya berubah setelah transisi dinyatakan sah. DIAJUKAN menahan slot jadwal. DITOLAK, DIBATALKAN, dan DIKEMBALIKAN tidak menahan jadwal. DIAJUKAN tidak dihitung dalam kuota laptop; hanya DISETUJUI dan DIPINJAM yang dihitung. Keputusan ini dicatat di `docs/asumsi.md` dan diuji di `KeputusanMinggu09Test`.

## Kendala
Validasi kuota harus membatasi hitungan pada laptop aktif milik peminjam yang sama. Saya memastikan pemeriksaan bentrok dan kuota dilakukan sebelum peminjaman baru ditambahkan, sehingga kegagalan tidak meninggalkan jadwal dalam keadaan berubah sebagian.

## Penggunaan AI
- Alat yang dipakai: OpenAI Codex
- Bagian yang dibantu AI: implementasi `Peminjaman`, `JadwalPeminjaman`, exception domain, tes, dan dokumentasi keputusan.
- Prompt utama: “kerjakan minggu 9 jangan ada minggu aktif txt agar bisa push ke github”
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya mempertahankan keputusan aturan ambigu yang sudah tercatat di `docs/asumsi.md`, agar perilaku jadwal dan kuota konsisten dengan tes.
- Satu hal yang saya pahami lebih baik sekarang: validasi sebelum mutasi mencegah status atau jadwal tertinggal dalam keadaan setengah berubah ketika operasi gagal.
