package id.ac.upb.asetpinjam.exception;

/** Kuota peminjaman laptop seorang peminjam sudah habis. */
public class KuotaHabisException extends AsetPinjamException {

    public KuotaHabisException(String idPeminjam, int kuota) {
        super("Peminjam " + idPeminjam + " telah mencapai kuota laptop " + kuota);
    }
}
