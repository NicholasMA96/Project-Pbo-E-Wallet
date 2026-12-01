// Class Akun: membungkus (encapsulate) data akun e-wallet
public class Akun {

    // atribut dideklarasikan private (information hiding)
    // hanya bisa diakses lewat method get dan set
    private String namaPemilik;
    private String nomorAkun;
    private double saldo;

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
}
