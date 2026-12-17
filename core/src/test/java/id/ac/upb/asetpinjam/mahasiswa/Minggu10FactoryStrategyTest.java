package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.JenisAset;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week10")
class Minggu10FactoryStrategyTest {

    @Test
    void factoryMenolakKapasitasNol() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMeneruskanAtributLaptopDenganUrutanYangBenar() {
        var laptop = (id.ac.upb.asetpinjam.model.Laptop)
                AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop", "Ryzen/16GB", "INV-99");
        assertThat(laptop.getSpesifikasi()).isEqualTo("Ryzen/16GB");
        assertThat(laptop.getNomorInventaris()).isEqualTo("INV-99");
    }

    @Test
    void factoryMenolakJumlahAtributBerlebih() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "30", "ekstra"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakTingkatRisikoDenganKapitalisasiSalah() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Mikroskop", "Lab", "tinggi"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaMeneruskanAsetDanHariKeStrategi() {
        var aset = TestSupport.ruang("R-1");
        var hasil = new LayananDenda((diterima, hari) -> {
            assertThat(diterima).isSameAs(aset);
            assertThat(hari).isEqualTo(4);
            return 125L;
        }).hitung(aset, 4);
        assertThat(hasil).isEqualTo(125L);
    }

    @Test
    void strategiDendaDapatDigantiPadaLayananBerbeda() {
        var aset = TestSupport.ruang("R-1");
        var pertama = new LayananDenda((a, hari) -> 10L);
        var kedua = new LayananDenda((a, hari) -> 20L);
        assertThat(pertama.hitung(aset, 1)).isEqualTo(10L);
        assertThat(kedua.hitung(aset, 1)).isEqualTo(20L);
    }

    @Test
    void bentrokPadaBatasWaktuMemakaiRentangSetengahTerbuka() {
        var jadwal = new JadwalPeminjaman(2);
        var peminjam = TestSupport.peminjam("P1");
        jadwal.tambah(pinjam("1", peminjam, TestSupport.ruang("R-1"), 9, 11));
        assertThat(jadwal.bentrok(pinjam("2", peminjam, TestSupport.ruang("R-1"), 11, 12))).isFalse();
    }
}
