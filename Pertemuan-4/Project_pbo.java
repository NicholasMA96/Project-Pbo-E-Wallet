import java.util.Scanner;

public class Project_pbo {

    // ===== FUNGSI VOID (tidak mengembalikan nilai) =====

    // fungsi tanpa parameter: menampilkan menu
    static void tampilkanMenu() {
        System.out.println("=== E-WALLET ===");
        System.out.println("1. Lihat Info Akun");
        System.out.println("2. Top-Up Saldo");
        System.out.println("3. Bayar");
        System.out.print("Pilih menu : ");
    }

    // fungsi dengan 3 parameter: menampilkan info akun
    static void lihatInfo(String namaPemilik, String nomorAkun, double saldo) {
        System.out.println("Nama Pemilik : " + namaPemilik);
        System.out.println("Nomor Akun   : " + nomorAkun);
        System.out.println("Saldo        : Rp" + saldo);
    }

    // fungsi dengan 2 parameter: menampilkan hasil transaksi
    static void tampilkanHasil(boolean statusTransaksi, double saldo) {
        System.out.println("Status transaksi : " + statusTransaksi);
        System.out.println("Saldo sekarang   : Rp" + saldo);
    }

    // ===== FUNGSI RETURNING VALUE (mengembalikan nilai) =====

    // mengembalikan boolean: cek nominal top-up valid (minimal 10.000)
    static boolean cekTopUp(double nominalTopUp) {
        return nominalTopUp >= 10000;
    }

    // mengembalikan double: saldo baru setelah top-up
    static double hitungTopUp(double saldo, double nominalTopUp) {
        return saldo + nominalTopUp;
    }

    // mengembalikan boolean: cek saldo cukup untuk bayar
    static boolean cekSaldoCukup(double saldo, double nominalBayar) {
        return nominalBayar <= saldo;
    }

    // mengembalikan double: saldo baru setelah bayar
    static double hitungBayar(double saldo, double nominalBayar) {
        return saldo - nominalBayar;
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        // deklarasi tipe data dan variabel
        String namaPemilik = "Nic";
        String nomorAkun = "0812345678";
        double saldo = 50000;
        double nominalTopUp;
        double nominalBayar;
        int kodeMenu;
        boolean statusTransaksi = false;

        Scanner kbd = new Scanner(System.in);

        // memanggil fungsi menu
        tampilkanMenu();
        kodeMenu = kbd.nextInt();

        switch (kodeMenu) {
            case 1:
                // memanggil fungsi, kirim 3 argumen
                lihatInfo(namaPemilik, nomorAkun, saldo);
                break;

            case 2:
                System.out.print("Nominal top-up : Rp");
                nominalTopUp = kbd.nextDouble();

                // fungsi cekTopUp mengembalikan true/false
                if (cekTopUp(nominalTopUp)) {
                    saldo = hitungTopUp(saldo, nominalTopUp);
                    statusTransaksi = true;
                } else {
                    statusTransaksi = false;
                    System.out.println("Minimal top-up Rp10000");
                }

                tampilkanHasil(statusTransaksi, saldo);
                break;

            case 3:
                System.out.print("Nominal bayar : Rp");
                nominalBayar = kbd.nextDouble();

                // fungsi cekSaldoCukup mengembalikan true/false
                if (cekSaldoCukup(saldo, nominalBayar)) {
                    saldo = hitungBayar(saldo, nominalBayar);
                    statusTransaksi = true;
                } else {
                    statusTransaksi = false;
                    System.out.println("Saldo tidak cukup!");
                }

                tampilkanHasil(statusTransaksi, saldo);
                break;

            default:
                System.out.println("Menu tidak tersedia!");
        }
    }
}
