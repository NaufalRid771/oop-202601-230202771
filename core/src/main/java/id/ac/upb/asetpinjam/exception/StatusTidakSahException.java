package id.ac.upb.asetpinjam.exception;

import id.ac.upb.asetpinjam.model.StatusPeminjaman;

/** Perpindahan status peminjaman tidak sah. */
public class StatusTidakSahException extends AsetPinjamException {

    public StatusTidakSahException(StatusPeminjaman asal, StatusPeminjaman tujuan) {
        super("Perpindahan status peminjaman dari " + asal + " ke " + tujuan + " tidak sah");
    }
}
