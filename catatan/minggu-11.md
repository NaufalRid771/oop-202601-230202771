# Catatan Minggu 11: Persistensi Data: DAO dan JDBC

## Yang saya kerjakan
Saya mengimplementasikan operasi CRUD aset di `JdbcAsetDAO` dan operasi simpan, cari, serta ubah status peminjaman di `JdbcPeminjamanDAO`. Semua input SQL dikirim melalui `PreparedStatement`, dan resource JDBC ditutup dengan try-with-resources. Kegagalan SQL dibungkus sebagai `DataAksesException`.

## Keputusan desain
Kolom atribut khas disimpan pada satu tabel `aset`, mengikuti skema yang disediakan; kolom yang tidak sesuai jenis diisi `NULL`. Pembacaan aset membuat objek melalui `AsetFactory`, kemudian memulihkan status dan kondisi. Saat membaca peminjaman, DAO memakai join untuk data peminjam dan `AsetDAO` untuk memuat aset.

## Kendala
Setiap jenis aset memiliki atribut khas berbeda sementara skema memakai satu tabel. Saya memusatkan pengisian kolom atribut pada helper agar urutan parameter insert dan update konsisten. Tes integrasi minggu ini membutuhkan PostgreSQL dan variabel lingkungan `DB_URL`, `DB_USER`, serta `DB_PASSWORD`.

## Penggunaan AI
- Alat yang dipakai: OpenAI Codex
- Bagian yang dibantu AI: implementasi `JdbcAsetDAO`, `JdbcPeminjamanDAO`, dan penyusunan catatan minggu 11.
- Prompt utama: “Coba ulangi kerjakan minggu 11.”
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya memastikan pemetaan kolom mengikuti `sql/schema.sql`; peminjaman dibaca dengan join peminjam dan aset dimuat melalui DAO aset agar tanggung jawab akses data tetap terpisah.
- Satu hal yang saya pahami lebih baik sekarang: `PreparedStatement` memisahkan nilai masukan dari teks SQL, sementara DAO menjaga agar akses database terpisah dari model.
