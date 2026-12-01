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

    // fungsi dengan parameter object Akun: data diambil lewat getter
    static void lihatInfo(Akun akun) {
        System.out.println("Nama Pemilik : " + akun.getNamaPemilik());
        System.out.println("Nomor Akun   : " + akun.getNomorAkun());
        System.out.println("Saldo        : Rp" + akun.getSaldo());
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
        // membuat object dari class Akun
        Akun akun = new Akun();

        // mengisi data lewat setter (tidak bisa akses atribut langsung)
        akun.setNamaPemilik("Nic");
        akun.setNomorAkun("0812345678");
        akun.setSaldo(50000);

        // deklarasi variabel lain
        double nominalTopUp;
        double nominalBayar;
        int kodeMenu;
        boolean statusTransaksi = false;

        Scanner kbd = new Scanner(System.in);

        tampilkanMenu();
        kodeMenu = kbd.nextInt();

        switch (kodeMenu) {
            case 1:
                // kirim object akun ke fungsi
                lihatInfo(akun);
                break;

            case 2:
                System.out.print("Nominal top-up : Rp");
                nominalTopUp = kbd.nextDouble();

                if (cekTopUp(nominalTopUp)) {
                    // ambil saldo pakai getter, simpan saldo baru pakai setter
                    akun.setSaldo(hitungTopUp(akun.getSaldo(), nominalTopUp));
                    statusTransaksi = true;
                } else {
                    statusTransaksi = false;
                    System.out.println("Minimal top-up Rp10000");
                }

                tampilkanHasil(statusTransaksi, akun.getSaldo());
                break;

            case 3:
                System.out.print("Nominal bayar : Rp");
                nominalBayar = kbd.nextDouble();

                if (cekSaldoCukup(akun.getSaldo(), nominalBayar)) {
                    akun.setSaldo(hitungBayar(akun.getSaldo(), nominalBayar));
                    statusTransaksi = true;
                } else {
                    statusTransaksi = false;
                    System.out.println("Saldo tidak cukup!");
                }

                tampilkanHasil(statusTransaksi, akun.getSaldo());
                break;

            default:
                System.out.println("Menu tidak tersedia!");
        }
    }
}
