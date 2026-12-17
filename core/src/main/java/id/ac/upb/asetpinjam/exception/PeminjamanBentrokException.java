package id.ac.upb.asetpinjam.exception;

/** Jadwal peminjaman bentrok. */
public class PeminjamanBentrokException extends AsetPinjamException {

    public PeminjamanBentrokException(String kodeAset) {
        super("Jadwal aset " + kodeAset + " bentrok dengan peminjaman lain");
    }
}
