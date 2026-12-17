package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Kondisi;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;
import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.JenisAset;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Minggu 11: implementasi JDBC. WAJIB PreparedStatement (tidak boleh menggabung string SQL dengan input),
 * try-with-resources, dan SQLException dibungkus DataAksesException.
 * Pembuatan objek dari baris database gunakan AsetFactory (minggu 10).
 */
public class JdbcAsetDAO implements AsetDAO {

    private final Supplier<Connection> sumberKoneksi;

    public JdbcAsetDAO(Supplier<Connection> sumberKoneksi) {
        this.sumberKoneksi = sumberKoneksi;
    }

    @Override
    public void simpan(Aset aset) {
        String sql = "INSERT INTO aset (kode, nama, jenis, status, kondisi, kapasitas, spesifikasi, "
                + "nomor_inventaris, laboratorium, tingkat_risiko) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection koneksi = sumberKoneksi.get();
                PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            isiParameterAset(pernyataan, aset);
            pernyataan.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan aset " + aset.getKode(), e);
        }
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        String sql = "SELECT kode, nama, jenis, status, kondisi, kapasitas, spesifikasi, nomor_inventaris, "
                + "laboratorium, tingkat_risiko FROM aset WHERE kode = ?";
        try (Connection koneksi = sumberKoneksi.get();
                PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, kode);
            try (ResultSet hasil = pernyataan.executeQuery()) {
                return hasil.next() ? Optional.of(buatAset(hasil)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari aset " + kode, e);
        }
    }

    @Override
    public List<Aset> semua() {
        String sql = "SELECT kode, nama, jenis, status, kondisi, kapasitas, spesifikasi, nomor_inventaris, "
                + "laboratorium, tingkat_risiko FROM aset";
        try (Connection koneksi = sumberKoneksi.get();
                PreparedStatement pernyataan = koneksi.prepareStatement(sql);
                ResultSet hasil = pernyataan.executeQuery()) {
            List<Aset> aset = new ArrayList<>();
            while (hasil.next()) {
                aset.add(buatAset(hasil));
            }
            return List.copyOf(aset);
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memuat semua aset", e);
        }
    }

    @Override
    public void perbarui(Aset aset) {
        String sql = "UPDATE aset SET nama = ?, status = ?, kondisi = ?, kapasitas = ?, spesifikasi = ?, "
                + "nomor_inventaris = ?, laboratorium = ?, tingkat_risiko = ? WHERE kode = ?";
        try (Connection koneksi = sumberKoneksi.get();
                PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, aset.getNama());
            pernyataan.setString(2, aset.getStatus().name());
            pernyataan.setString(3, aset.getKondisi().name());
            isiAtributKhas(pernyataan, aset, 4);
            pernyataan.setString(9, aset.getKode());
            if (pernyataan.executeUpdate() == 0) {
                throw new DataAksesException("Aset tidak ditemukan: " + aset.getKode(), null);
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui aset " + aset.getKode(), e);
        }
    }

    @Override
    public boolean hapus(String kode) {
        String sql = "DELETE FROM aset WHERE kode = ?";
        try (Connection koneksi = sumberKoneksi.get();
                PreparedStatement pernyataan = koneksi.prepareStatement(sql)) {
            pernyataan.setString(1, kode);
            return pernyataan.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus aset " + kode, e);
        }
    }

    private static Aset buatAset(ResultSet hasil) throws SQLException {
        String jenis = hasil.getString("jenis");
        String[] atribut = switch (jenis) {
            case "RUANG" -> new String[] {Integer.toString(hasil.getInt("kapasitas"))};
            case "LAPTOP" -> new String[] {hasil.getString("spesifikasi"), hasil.getString("nomor_inventaris")};
            case "ALAT_LAB" -> new String[] {hasil.getString("laboratorium"), hasil.getString("tingkat_risiko")};
            default -> throw new IllegalArgumentException("Jenis aset tidak dikenal: " + jenis);
        };
        Aset aset = AsetFactory.buat(JenisAset.valueOf(jenis),
                hasil.getString("kode"), hasil.getString("nama"), atribut);
        aset.setStatus(StatusAset.valueOf(hasil.getString("status")));
        aset.setKondisi(Kondisi.valueOf(hasil.getString("kondisi")));
        return aset;
    }

    private static void isiParameterAset(PreparedStatement pernyataan, Aset aset) throws SQLException {
        pernyataan.setString(1, aset.getKode());
        pernyataan.setString(2, aset.getNama());
        pernyataan.setString(3, aset.getJenis().name());
        pernyataan.setString(4, aset.getStatus().name());
        pernyataan.setString(5, aset.getKondisi().name());
        isiAtributKhas(pernyataan, aset, 6);
    }

    private static void isiAtributKhas(PreparedStatement pernyataan, Aset aset, int awal) throws SQLException {
        pernyataan.setNull(awal, java.sql.Types.INTEGER);
        for (int i = 1; i <= 4; i++) {
            pernyataan.setNull(awal + i, java.sql.Types.VARCHAR);
        }
        if (aset instanceof Ruang ruang) {
            pernyataan.setInt(awal, ruang.getKapasitas());
        } else if (aset instanceof Laptop laptop) {
            pernyataan.setString(awal + 1, laptop.getSpesifikasi());
            pernyataan.setString(awal + 2, laptop.getNomorInventaris());
        } else if (aset instanceof AlatLab alatLab) {
            pernyataan.setString(awal + 3, alatLab.getLaboratorium());
            pernyataan.setString(awal + 4, alatLab.getTingkatRisiko().name());
        }
    }
}
