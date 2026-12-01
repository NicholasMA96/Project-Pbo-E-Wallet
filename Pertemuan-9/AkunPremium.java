// Class AkunPremium: child dari Akun (inheritance pakai extends)
// otomatis punya semua atribut, getter, dan setter milik Akun
public class AkunPremium extends Akun {

    // constructor: panggil constructor parent lewat super(...)
    public AkunPremium(String namaPemilik, String nomorAkun, double saldo) {
        super(namaPemilik, nomorAkun, saldo);
    }

    // override: Premium minimal top-up lebih kecil (Rp5000)
    @Override
    public double getMinTopUp() {
        return 5000;
    }

    // override: Premium dapat cashback 1% dari nominal bayar
    @Override
    public double hitungCashback(double nominalBayar) {
        return nominalBayar * 1 / 100;
    }

    // override: jenis akun
    @Override
    public String getJenisAkun() {
        return "Premium";
    }
}
