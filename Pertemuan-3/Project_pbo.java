import java.util.Scanner;

public class Project_pbo {

    // METHOD 1: menampilkan info akun
    static void lihatInfo(String namaPemilik, String nomorAkun, double saldo) {
        System.out.println("Nama Pemilik : " + namaPemilik);
        System.out.println("Nomor Akun   : " + nomorAkun);
        System.out.println("Saldo        : Rp" + saldo);
    }

    // METHOD 2: menghitung saldo baru setelah top-up
    static double hitungTopUp(double saldo, double nominalTopUp) {
        return saldo + nominalTopUp;   // ekspresi penjumlahan
    }

    public static void main(String[] args) {
        // deklarasi tipe data dan variabel
        String namaPemilik = "Nic";
        String nomorAkun = "0812345678";
        double saldo = 50000;
        double nominalTopUp;
        double nominalBayar;
        int kodeMenu;
        boolean statusTransaksi = false;

        // Scanner untuk membaca input dari keyboard
        Scanner kbd = new Scanner(System.in);

        // tampilkan menu
        System.out.println("=== E-WALLET ===");
        System.out.println("1. Lihat Info Akun");
        System.out.println("2. Top-Up Saldo");
        System.out.println("3. Bayar");
        System.out.print("Pilih menu : ");
        kodeMenu = kbd.nextInt();

        // control statement: switch untuk memilih menu
        switch (kodeMenu) {
            case 1:
                lihatInfo(namaPemilik, nomorAkun, saldo);
                break;

            case 2:
                System.out.print("Nominal top-up : Rp");
                nominalTopUp = kbd.nextDouble();

                // control statement: if-else, minimal top-up 10.000
                if (nominalTopUp >= 10000) {
                    saldo = hitungTopUp(saldo, nominalTopUp);
                    statusTransaksi = true;
                } else {
                    statusTransaksi = false;
                }

                System.out.println("Status transaksi : " + statusTransaksi);
                System.out.println("Saldo sekarang   : Rp" + saldo);
                break;

            case 3:
                System.out.print("Nominal bayar : Rp");
                nominalBayar = kbd.nextDouble();

                // control statement: if-else, cek saldo cukup atau tidak
                if (nominalBayar <= saldo) {
                    saldo = saldo - nominalBayar;
                    statusTransaksi = true;
                } else {
                    statusTransaksi = false;
                }

                System.out.println("Status transaksi : " + statusTransaksi);
                System.out.println("Saldo sekarang   : Rp" + saldo);
                break;

            default:
                System.out.println("Menu tidak tersedia!");
        }
    }
}
