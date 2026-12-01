// Class PembayaranCicilan: CHILD dari Pembayaran (extends)
// bayar nyicil per bulan dan dikenai bunga
public class PembayaranCicilan extends Pembayaran {

    // bunga 2% per bulan (flat), konstanta agar mudah diubah
    private static final double BUNGA_PER_BULAN = 2;

    private int tenor;          // lama cicilan (bulan)

    // constructor: panggil constructor parent lewat super(...), lalu isi atribut milik child
    public PembayaranCicilan(double nominal, int tenor) {
        super(nominal);
        this.tenor = tenor;
    }

    // getter
    public int getTenor() {
        return tenor;
    }

    // total bunga selama tenor
    public double hitungBunga() {
        return getNominal() * BUNGA_PER_BULAN / 100 * tenor;
    }

    // cicilan per bulan = total dibagi tenor (dibulatkan 2 angka di belakang koma)
    public double hitungCicilanPerBulan() {
        return Math.round(hitungTotal() / tenor * 100) / 100.0;
    }

    // override: total = nominal + bunga
    @Override
    public double hitungTotal() {
        return getNominal() + hitungBunga();
    }

    // override: yang dipotong sekarang hanya cicilan pertama
    @Override
    public double hitungBayarSekarang() {
        return hitungCicilanPerBulan();
    }

    // override: cicilan tidak dapat cashback
    @Override
    public boolean dapatCashback() {
        return false;
    }

    // override: nama jenis pembayaran
    @Override
    public String getJenisPembayaran() {
        return "Cicilan " + tenor + " bulan";
    }

    // override: rincian lebih lengkap
    @Override
    public void tampilkanRincian() {
        System.out.println("Jenis Pembayaran : " + getJenisPembayaran());
        System.out.println("Nominal          : Rp" + getNominal());
        System.out.println("Bunga (" + BUNGA_PER_BULAN + "%/bulan) : Rp" + hitungBunga());
        System.out.println("Total Bayar      : Rp" + hitungTotal());
        System.out.println("Cicilan/bulan    : Rp" + hitungCicilanPerBulan());
        System.out.println("Sisa setelah cicilan 1 : Rp" + Math.round((hitungTotal() - hitungCicilanPerBulan()) * 100) / 100.0);
    }
}
