package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * Buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null || atribut == null) {
            throw new IllegalArgumentException("jenis dan atribut tidak boleh null");
        }
        try {
            return switch (jenis) {
                case RUANG -> {
                    wajibJumlah(atribut, 1);
                    yield new Ruang(kode, nama, Integer.parseInt(atribut[0]));
                }
                case LAPTOP -> {
                    wajibJumlah(atribut, 2);
                    yield new Laptop(kode, nama, atribut[0], atribut[1]);
                }
                case ALAT_LAB -> {
                    wajibJumlah(atribut, 2);
                    yield new AlatLab(kode, nama, atribut[0], TingkatRisiko.valueOf(atribut[1]));
                }
            };
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException("atribut aset tidak sah", e);
        }
    }

    private static void wajibJumlah(String[] atribut, int jumlah) {
        if (atribut.length != jumlah) {
            throw new IllegalArgumentException("jumlah atribut tidak sesuai jenis aset");
        }
    }
}
