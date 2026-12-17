package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import id.ac.upb.asetpinjam.exception.DataAksesException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Minggu 11. Aturan sama dengan JdbcAsetDAO. Aset dimuat lewat AsetDAO yang diberikan,
 * peminjam dari tabel peminjam (join atau query terpisah, keputusan Anda).
 */
public class JdbcPeminjamanDAO implements PeminjamanDAO {

    private final Supplier<Connection> sumberKoneksi;
    private final AsetDAO asetDao;

    public JdbcPeminjamanDAO(Supplier<Connection> sumberKoneksi, AsetDAO asetDao) {
        this.sumberKoneksi = sumberKoneksi;
        this.asetDao = asetDao;
    }

    @Override
    public void simpan(Peminjaman peminjaman) {
        String sql = "INSERT INTO peminjaman (id, peminjam_id, aset_kode, mulai, selesai, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection koneksi = sumberKoneksi.get();
                PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, peminjaman.getId());
            pernyataan.setString(2, peminjaman.getPeminjam().id());
            pernyataan.setString(3, peminjaman.getAset().getKode());
            pernyataan.setTimestamp(4, Timestamp.valueOf(peminjaman.getMulai()));
            pernyataan.setTimestamp(5, Timestamp.valueOf(peminjaman.getSelesai()));
            pernyataan.setString(6, peminjaman.getStatus().name());
            pernyataan.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan peminjaman " + peminjaman.getId(), e);
        }
    }

    @Override
    public Optional<Peminjaman> cariById(String id) {
        String sql = "SELECT peminjaman.id, peminjam_id, peminjam.nama AS nama_peminjam, aset_kode, "
                + "mulai, selesai, status FROM peminjaman JOIN peminjam "
                + "ON peminjaman.peminjam_id = peminjam.id WHERE peminjaman.id = ?";
        String idPeminjam;
        String namaPeminjam;
        String kodeAset;
        Timestamp mulai;
        Timestamp selesai;
        String status;
        try (Connection koneksi = sumberKoneksi.get();
                PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, id);
            try (ResultSet hasil = pernyataan.executeQuery()) {
                if (!hasil.next()) {
                    return Optional.empty();
                }
                idPeminjam = hasil.getString("peminjam_id");
                namaPeminjam = hasil.getString("nama_peminjam");
                kodeAset = hasil.getString("aset_kode");
                mulai = hasil.getTimestamp("mulai");
                selesai = hasil.getTimestamp("selesai");
                status = hasil.getString("status");
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari peminjaman " + id, e);
        }
        var aset = asetDao.cariByKode(kodeAset)
                .orElseThrow(() -> new DataAksesException("Aset peminjaman tidak ditemukan: " + kodeAset, null));
        Peminjaman peminjaman = new Peminjaman(id, new Peminjam(idPeminjam, namaPeminjam), aset,
                mulai.toLocalDateTime(), selesai.toLocalDateTime());
        peminjaman.setStatusDariPenyimpanan(StatusPeminjaman.valueOf(status));
        return Optional.of(peminjaman);
    }

    @Override
    public boolean perbaruiStatus(String id, StatusPeminjaman status) {
        String sql = "UPDATE peminjaman SET status = ? WHERE id = ?";
        try (Connection koneksi = sumberKoneksi.get();
                PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, status.name());
            pernyataan.setString(2, id);
            return pernyataan.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui status peminjaman " + id, e);
        }
    }
}
