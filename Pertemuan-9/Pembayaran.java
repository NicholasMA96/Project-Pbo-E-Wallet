// Class Pembayaran: PARENT class untuk semua jenis pembayaran
// (dibuat seperti Akun: atribut private, diakses lewat getter)
public class Pembayaran {

    private double nominal;     // nominal tagihan sebelum bunga

    // constructor parent
    public Pembayaran(double nominal) {
        this.nominal = nominal;
    }

    // getter
    public double getNominal() {
        return nominal;
    }

    // total yang harus dibayar (default: sama dengan nominal), akan di-override oleh child
    public double hitungTotal() {
        return nominal;
    }

    // jumlah yang dipotong dari saldo SEKARANG (default: total)
    public double hitungBayarSekarang() {
        return hitungTotal();
    }

    // apakah pembayaran ini dapat cashback (default: ya)
    public boolean dapatCashback() {
        return true;
    }

    // nama jenis pembayaran
    public String getJenisPembayaran() {
        return "Umum";
    }

    // menampilkan rincian pembayaran (akan di-override oleh child)
    public void tampilkanRincian() {
        System.out.println("Jenis Pembayaran : " + getJenisPembayaran());
        System.out.println("Nominal          : Rp" + nominal);
        System.out.println("Total Bayar      : Rp" + hitungTotal());
    }
}
