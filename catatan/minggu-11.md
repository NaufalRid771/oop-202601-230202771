# Catatan Minggu 11: Persistensi Data: DAO dan JDBC

## Yang saya kerjakan
Saya melengkapi `JdbcAsetDAO` untuk menyimpan, mencari, menampilkan, memperbarui, dan menghapus aset. Saya juga melengkapi `JdbcPeminjamanDAO` untuk menyimpan peminjaman, membaca peminjaman beserta peminjam dan asetnya, serta memperbarui status. Operasi SQL memakai `PreparedStatement`, dan kegagalan SQL dibungkus menjadi `DataAksesException`.

## Keputusan desain
Kolom atribut khas disimpan pada satu tabel `aset`, mengikuti skema yang disediakan. Kolom yang tidak sesuai jenis aset diisi `NULL`. Pembacaan aset membentuk objek menggunakan `AsetFactory`, lalu mengembalikan status dan kondisi yang tersimpan. Saat membaca peminjaman, data peminjam diambil dengan join dan aset dimuat melalui `AsetDAO`.

## Kendala
Setiap jenis aset memiliki kolom atribut khas yang berbeda, sedangkan skema memakai satu tabel. Saya memusatkan pengisian kolom atribut pada satu helper agar posisi parameter insert dan update konsisten.

## Penggunaan AI
- Alat yang dipakai: OpenAI Codex
- Bagian yang dibantu AI: implementasi `JdbcAsetDAO`, `JdbcPeminjamanDAO`, dan penyusunan catatan minggu 11.
- Prompt utama: “kerjakan minggu 11”
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Implementasi mengikuti skema `sql/schema.sql` yang tersedia dan peminjaman dibaca dengan join peminjam serta DAO aset sesuai kontrak kelas.
- Satu hal yang saya pahami lebih baik sekarang: `PreparedStatement` memisahkan nilai masukan dari teks SQL, sementara DAO menjaga agar logika akses database terpisah dari model.
