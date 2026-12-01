// Class Akun: membungkus (encapsulate) data akun e-wallet
public class Akun {

    // atribut dideklarasikan private (information hiding)
    // hanya bisa diakses lewat method get dan set
    private String namaPemilik;
    private String nomorAkun;
    private double saldo;

    // ===== CONSTRUCTOR: dijalankan otomatis saat object dibuat dengan new =====
    // nama constructor sama dengan nama class dan tidak punya return type
    public Akun(String namaPemilik, String nomorAkun, double saldo) {
        this.namaPemilik = namaPemilik;
        this.nomorAkun = nomorAkun;
        setSaldo(saldo);   // lewat setter agar validasi saldo tetap dipakai
    }

    // ===== GETTER: mengambil nilai atribut private =====
    public String getNamaPemilik() {
        return namaPemilik;
    }

    public String getNomorAkun() {
        return nomorAkun;
    }

    public double getSaldo() {
        return saldo;
    }

    // ===== SETTER: mengubah nilai atribut private =====
    public void setNamaPemilik(String namaPemilik) {
        this.namaPemilik = namaPemilik;
    }

    public void setNomorAkun(String nomorAkun) {
        this.nomorAkun = nomorAkun;
    }

    public void setSaldo(double saldo) {
        // validasi di setter: saldo tidak boleh negatif
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }

    // ===== ATURAN AKUN REGULER (bisa di-override oleh child class) =====

    // minimal top-up akun reguler
    public double getMinTopUp() {
        return 10000;
    }

    // akun reguler tidak dapat cashback
    public double hitungCashback(double nominalBayar) {
        return 0;
    }

    // jenis akun
    public String getJenisAkun() {
        return "Reguler";
    }
}
