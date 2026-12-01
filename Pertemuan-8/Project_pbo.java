import java.util.Scanner;
public class Project_pbo {
    static int jumlahTransaksi = 0;

    static void tampilkanMenu(){
        System.out.println("===Fitur===");
        System.out.println("1. Lihat Info Akun ");
        System.out.println("2. Top-Up Saldo");
        System.out.println("3. Bayar");
        System.out.println("0. Keluar");
        System.out.print("Masukan Kode Fitur : ");
    }

    static void lihatInfo(Akun akun){
        System.out.println("Nama Pemilik                : " + akun.getNamaPemilik());
        System.out.println("Nomor Akun                  : " + akun.getNomorAkun());
        System.out.println("Jenis Akun                  : " + akun.getJenisAkun());
        System.out.println("Saldo                       : Rp." + akun.getSaldo());
        System.out.println("Jumlah Transaksi            : " + jumlahTransaksi);
    }

    static void tampilkanHasil(boolean statusTransaksi, double Saldo){
        System.out.println("Saldo Sekarang      :Rp. "+Saldo);
        System.out.println("Status Transaksi    : "+statusTransaksi);
    }

    static boolean cekTopUp(double nominalTopUp, double minTopUp){
        return nominalTopUp>=minTopUp;
    }

    static double hitungTopUp(double Saldo, double nominalTopUp){
        return Saldo + nominalTopUp;
    }

    static boolean cekSaldoCukup(double Saldo, double nominalBayar){
        System.out.println("    Starting cekSaldoCukup");
        boolean hasil = nominalBayar<= Saldo;
        System.out.println("    Leaving cekSaldoCukup");
        return hasil;
    }
    
    static double hitungBayar(double Saldo, double nominalBayar){
        System.out.println("    Starting hitungBayar");
        double temp;
        temp = Saldo - nominalBayar;
        System.out.println("    Di dalam hitungBayar : saldo(salinan) = " + Saldo + ", temp = " + temp);
        System.out.println("    Leaving hitungBayar");
        return temp;
    }

    static boolean prosesTopUp(Akun akun, double nominalTopUp) {
        boolean status = false;

        if (cekTopUp(nominalTopUp, akun.getMinTopUp())) {
            akun.setSaldo(hitungTopUp(akun.getSaldo(), nominalTopUp));
            System.out.println("Di dalam prosesTopUp: saldo diubah lewat reference akun");
            jumlahTransaksi++;
            status = true;
        } else {
            System.out.println("Minimal top-up Rp" + akun.getMinTopUp());
        }
        return status;
    }

    // menerima object Pembayaran (bisa PembayaranLunas atau PembayaranCicilan)
    static boolean prosesBayar(Akun akun, Pembayaran pembayaran) {
        boolean status = false;
        System.out.println("Starting prosesBayar");

        pembayaran.tampilkanRincian();
        double jumlahBayarSekarang = pembayaran.hitungBayarSekarang();

        System.out.println("prosesBayar calling cekSaldoCukup");
        if (cekSaldoCukup(akun.getSaldo(), jumlahBayarSekarang)) {

            System.out.println("prosesBayar calling hitungBayar");
            double saldoLama = akun.getSaldo();
            double saldoBaru = hitungBayar(saldoLama, jumlahBayarSekarang);

            System.out.println("Setelah hitungBayar: saldoLama masih " + saldoLama);
            akun.setSaldo(saldoBaru);

            // cashback hanya untuk pembayaran lunas (cicilan: dapatCashback() = false)
            if (pembayaran.dapatCashback()) {
                double cashback = akun.hitungCashback(pembayaran.getNominal());
                if (cashback > 0) {
                    akun.setSaldo(akun.getSaldo() + cashback);
                    System.out.println("Cashback         : Rp" + cashback);
                }
            }

            jumlahTransaksi++;
            status = true;
        } else {
            System.out.println("Saldo tidak cukup!");
        }

        System.out.println("Leaving prosesBayar");
        return status;
    }

    public static void main(String[] args){
        Akun akun = new AkunPremium("Nic", "0812345678", 50000);
        double nominalTopUp; 
        double nominalBayar;
        int kodefitur;
        int metodeBayar;
        int tenor;
        Pembayaran pembayaran;
        boolean statusTransaksi = false;

        Scanner input = new Scanner(System.in);


        do {
            tampilkanMenu();
            kodefitur = input.nextInt();

            switch (kodefitur) {
                case 1:
                    lihatInfo(akun);
                    break;
                
                case 2:
                    System.out.print("Nominal Top-Up : Rp");
                    nominalTopUp = input.nextDouble();

                    statusTransaksi = prosesTopUp(akun, nominalTopUp);
                    tampilkanHasil(statusTransaksi, akun.getSaldo());
                    break;
                
                case 3:
                    System.out.print("Nominal Pembayaran :Rp. ");
                    nominalBayar = input.nextDouble();

                    if (nominalBayar <= 0) {
                        System.out.println("Nominal tidak valid!");
                        break;
                    }

                    System.out.println("Metode Pembayaran:");
                    System.out.println("1. Langsung Lunas");
                    System.out.println("2. Cicil (bunga 2% per bulan)");
                    System.out.print("Pilih metode : ");
                    metodeBayar = input.nextInt();

                    pembayaran = null;
                    if (metodeBayar == 1) {
                        pembayaran = new PembayaranLunas(nominalBayar);
                    } else if (metodeBayar == 2) {
                        System.out.print("Tenor (3/6/12 bulan) : ");
                        tenor = input.nextInt();
                        if (tenor == 3 || tenor == 6 || tenor == 12) {
                            pembayaran = new PembayaranCicilan(nominalBayar, tenor);
                        } else {
                            System.out.println("Tenor tidak tersedia!");
                        }
                    } else {
                        System.out.println("Metode tidak tersedia!");
                    }

                    if (pembayaran != null) {
                        statusTransaksi = prosesBayar(akun, pembayaran);
                        tampilkanHasil(statusTransaksi, akun.getSaldo());
                    }
                    break;

                case 0:
                    System.out.println("Terima Kasih, " + akun.getNamaPemilik());
                    break;

                default:
                    System.out.println("Menu Tidak Tersedia!");
                }
                System.out.println();
            }while (kodefitur != 0);
       
        input.close();
    }

}