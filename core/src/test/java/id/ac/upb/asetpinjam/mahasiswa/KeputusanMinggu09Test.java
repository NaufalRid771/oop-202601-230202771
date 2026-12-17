package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week9")
class KeputusanMinggu09Test {
    @Test
    void pengajuanMenahanJadwalTetapiYangDitolakTidak() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        var peminjam = TestSupport.peminjam("P1");
        var diajukan = pinjam("1", peminjam, TestSupport.ruang("R-1"), 9, 11);
        jadwal.tambah(diajukan);
        assertThat(jadwal.bentrok(pinjam("2", peminjam, TestSupport.ruang("R-1"), 10, 12))).isTrue();
        diajukan.ubahStatus(StatusPeminjaman.DITOLAK);
        assertThat(jadwal.bentrok(pinjam("3", peminjam, TestSupport.ruang("R-1"), 10, 12))).isFalse();
    }

    @Test
    void diajukanTidakDihitungDalamKuotaLaptop() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        var peminjam = TestSupport.peminjam("P1");
        jadwal.tambah(pinjam("1", peminjam, TestSupport.laptop("L-1"), 8, 9));
        jadwal.ajukan(pinjam("2", peminjam, TestSupport.laptop("L-2"), 8, 9));
        assertThat(jadwal.semuaUrutMulai()).hasSize(2);
    }
}
