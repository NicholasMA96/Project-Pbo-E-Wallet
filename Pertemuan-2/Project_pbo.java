import java.util.Scanner;

public class Project_pbo {

    // METHOD 1: menampilkan info akun
    static void lihatInfo(String namaPemilik, String nomorAkun, double saldo) {
        System.out.println("Nama Pemilik : " + namaPemilik);
        System.out.println("Nomor Akun   : " + nomorAkun);
        System.out.println("Saldo        : Rp" + saldo);
    }

    // METHOD 2: menghitung saldo akhir (expression aritmatika)
    static double hitungSaldoAkhir(double saldo, double nominalTopUp, double nominalBayar) {
        return saldo + nominalTopUp - nominalBayar;
    }

    public static void main(String[] args) {
        // deklarasi tipe data dan variabel
        String namaPemilik = "Nic";
        String nomorAkun = "0812345678";
        double saldo = 50000;
        double nominalTopUp;
        double nominalBayar;
        double saldoAkhir;
        boolean statusTransaksi;

        // Scanner untuk membaca input dari keyboard
        Scanner kbd = new Scanner(System.in);

        System.out.println("=== E-WALLET ===");
        lihatInfo(namaPemilik, nomorAkun, saldo);

        System.out.print("Nominal top-up : Rp");
        nominalTopUp = kbd.nextDouble();
        System.out.print("Nominal bayar  : Rp");
        nominalBayar = kbd.nextDouble();

        // expression: menghitung saldo akhir
        saldoAkhir = hitungSaldoAkhir(saldo, nominalTopUp, nominalBayar);

        // expression relasional: hasilnya true/false
        statusTransaksi = saldoAkhir >= 0;

        System.out.println("Saldo akhir      : Rp" + saldoAkhir);
        System.out.println("Status transaksi : " + statusTransaksi);
    }
}
