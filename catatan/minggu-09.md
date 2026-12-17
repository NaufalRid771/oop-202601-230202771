# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya menerapkan validasi transisi status pada `Peminjaman.ubahStatus()` dan validasi bentrok serta kuota laptop pada `JadwalPeminjaman.ajukan()`. Kegagalan validasi terjadi sebelum jadwal berubah. Saya juga mengganti pesan exception TODO dengan pesan yang menyebut status, aset, atau peminjam beserta kuotanya.

## Keputusan desain
Perpindahan status mengikuti daftar pada `docs/aturan-bisnis.md`; status hanya berubah setelah transisi dinyatakan sah. DIAJUKAN menahan slot jadwal agar permintaan yang menunggu keputusan tidak saling bertabrakan. DITOLAK, DIBATALKAN, dan DIKEMBALIKAN tidak menahan jadwal. DIAJUKAN tidak dihitung dalam kuota laptop; kuota menghitung DISETUJUI dan DIPINJAM. Keputusan tersebut dicatat di `docs/asumsi.md` dan diuji pada `KeputusanMinggu09Test`.

## Kendala
Pemeriksaan kuota membatasi hitungan pada laptop milik peminjam yang sama dan pada status DISETUJUI atau DIPINJAM. Pemeriksaan bentrok dan kuota dilakukan sebelum peminjaman baru dimasukkan, sehingga kegagalan tidak meninggalkan jadwal yang berubah sebagian.

## Penggunaan AI
- Alat yang dipakai: OpenAI Codex
- Bagian yang dibantu AI: implementasi dan tes `Peminjaman`, `JadwalPeminjaman`, exception domain, serta dokumentasi keputusan.
- Prompt utama: “kerjakan catatan minggu ke-09”
- Yang saya ubah atau tolak dari saran AI, dan alasannya: —
- Satu hal yang saya pahami lebih baik sekarang: validasi perlu dilakukan sebelum mutasi agar kegagalan tidak meninggalkan status atau jadwal dalam keadaan setengah berubah.
