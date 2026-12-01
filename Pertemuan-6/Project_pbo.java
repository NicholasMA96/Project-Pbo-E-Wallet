import java.util.Scanner;

public class Project_pbo {

    // ===== FUNGSI VOID (tidak mengembalikan nilai) =====

    // fungsi tanpa parameter: menampilkan menu
    static void tampilkanMenu() {
        System.out.println("=== E-WALLET ===");
        System.out.println("1. Lihat Info Akun");
        System.out.println("2. Top-Up Saldo");
        System.out.println("3. Bayar");
        System.out.println("0. Selesai");
        System.out.print("Pilih menu : ");
    }

    // fungsi dengan parameter object Akun: data diambil lewat getter
    static void lihatInfo(Akun akun) {
        System.out.println("Nama Pemilik : " + akun.getNamaPemilik());
        System.out.println("Nomor Akun   : " + akun.getNomorAkun());
        System.out.println("Jenis Akun   : " + akun.getJenisAkun());
        System.out.println("Saldo        : Rp" + akun.getSaldo());
    }

    // fungsi dengan 2 parameter: menampilkan hasil transaksi
    static void tampilkanHasil(boolean statusTransaksi, double saldo) {
        System.out.println("Status transaksi : " + statusTransaksi);
        System.out.println("Saldo sekarang   : Rp" + saldo);
    }

    // ===== FUNGSI RETURNING VALUE (mengembalikan nilai) =====

    // mengembalikan boolean: cek nominal top-up valid (sesuai minimal top-up akun)
    static boolean cekTopUp(double nominalTopUp, double minTopUp) {
        return nominalTopUp >= minTopUp;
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
        // membuat object AkunPremium (child dari Akun), disimpan di variabel bertipe Akun
        // kalau mau akun reguler, ganti jadi: new Akun("Nic", "0812345678", 50000)
        Akun akun = new AkunPremium("Nic", "0812345678", 50000);

        // deklarasi variabel lain
        double nominalTopUp;
        double nominalBayar;
        double cashback;
        int kodeMenu;
        boolean statusTransaksi = false;

        Scanner kbd = new Scanner(System.in);

        // looping: menu terus tampil sampai user memilih 0 (Selesai)
        do {
            tampilkanMenu();
            kodeMenu = kbd.nextInt();

            switch (kodeMenu) {
                case 1:
                    lihatInfo(akun);
                    break;

                case 2:
                    System.out.print("Nominal top-up : Rp");
                    nominalTopUp = kbd.nextDouble();

                    // minimal top-up diambil dari akun (Premium Rp5000, Reguler Rp10000)
                    if (cekTopUp(nominalTopUp, akun.getMinTopUp())) {
                        akun.setSaldo(hitungTopUp(akun.getSaldo(), nominalTopUp));
                        statusTransaksi = true;
                    } else {
                        statusTransaksi = false;
                        System.out.println("Minimal top-up Rp" + akun.getMinTopUp());
                    }

                    tampilkanHasil(statusTransaksi, akun.getSaldo());
                    break;

                case 3:
                    System.out.print("Nominal bayar : Rp");
                    nominalBayar = kbd.nextDouble();

                    if (cekSaldoCukup(akun.getSaldo(), nominalBayar)) {
                        akun.setSaldo(hitungBayar(akun.getSaldo(), nominalBayar));
                        statusTransaksi = true;

                        // cashback: Premium 1%, Reguler 0 (langsung ditambah ke saldo)
                        cashback = akun.hitungCashback(nominalBayar);
                        if (cashback > 0) {
                            akun.setSaldo(akun.getSaldo() + cashback);
                            System.out.println("Cashback         : Rp" + cashback);
                        }
                    } else {
                        statusTransaksi = false;
                        System.out.println("Saldo tidak cukup!");
                    }

                    tampilkanHasil(statusTransaksi, akun.getSaldo());
                    break;

                case 0:
                    System.out.println("Terima kasih, " + akun.getNamaPemilik() + "!");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }

            System.out.println();
        } while (kodeMenu != 0);
    }
}
