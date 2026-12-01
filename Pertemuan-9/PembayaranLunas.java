// Class PembayaranLunas: CHILD dari Pembayaran (extends)
// bayar langsung lunas, tanpa bunga
public class PembayaranLunas extends Pembayaran {

    // constructor: panggil constructor parent lewat super(...)
    public PembayaranLunas(double nominal) {
        super(nominal);
    }

    // override: nama jenis pembayaran
    @Override
    public String getJenisPembayaran() {
        return "Langsung Lunas";
    }

    // hitungTotal(), hitungBayarSekarang(), dan dapatCashback() tidak di-override
    // jadi memakai versi parent: total = nominal, dipotong sekaligus, dapat cashback
}
