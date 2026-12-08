package Function;
import Inheritance.Akun;
import Inheritance.Pembayaran;

public class Ewallet {

    public static class SaldoTidakCukupException extends Exception{
        public SaldoTidakCukupException(String pesan){
            super(pesan);
        }
    }

    public static class NominalTidakValidException extends Exception{
        public NominalTidakValidException(String pesan){
            super(pesan);
        }
    }
    
    static int jumlahTransaksi = 0;
    static final int max_riwayat = 10;
    static Pembayaran[] riwayat = new Pembayaran[max_riwayat];
    static int jumlahRiwayat = 0;

    public static void tampilkanMenu(){
        System.out.println("===Fitur===");
        System.out.println("1. Lihat Info Akun ");
        System.out.println("2. Top-Up Saldo");
        System.out.println("3. Bayar");
        System.out.println("4. Riwayat Pembayaran");
        System.out.println("0. Keluar");
        System.out.print("Masukan Kode Fitur : ");
    }

    public static void lihatInfo(Akun akun){
        System.out.println("Nama Pemilik                : " + akun.getNamaPemilik());
        System.out.println("Nomor Akun                  : " + akun.getNomorAkun());
        System.out.println("Jenis Akun                  : " + akun.getJenisAkun());
        System.out.println("Saldo                       : Rp." + akun.getSaldo());
        System.out.println("Jumlah Transaksi            : " + jumlahTransaksi);
    }

    public static void tampilkanHasil(boolean statusTransaksi, double Saldo){
        System.out.println("Saldo Sekarang      :Rp. "+Saldo);
        System.out.println("Status Transaksi    : "+statusTransaksi);
    }

    public static boolean cekTopUp(double nominalTopUp, double minTopUp){
        return nominalTopUp>=minTopUp;
    }

    public static double hitungTopUp(double Saldo, double nominalTopUp){
        return Saldo + nominalTopUp;
    }

    public static boolean cekSaldoCukup(double Saldo, double nominalBayar){
        System.out.println("    Starting cekSaldoCukup");
        boolean hasil = nominalBayar<= Saldo;
        System.out.println("    Leaving cekSaldoCukup");
        return hasil;
    }
    
    public static double hitungBayar(double Saldo, double nominalBayar){
        System.out.println("    Starting hitungBayar");
        double temp;
        temp = Saldo - nominalBayar;
        System.out.println("    Di dalam hitungBayar : saldo(salinan) = " + Saldo + ", temp = " + temp);
        System.out.println("    Leaving hitungBayar");
        return temp;
    }
    public static void simpanRiwayat(Pembayaran pembayaran){
        if(jumlahRiwayat < max_riwayat){
            riwayat[jumlahRiwayat] = pembayaran;
            jumlahRiwayat++;
        } else {
            System.out.println("Riwayat Penuh! Pembayaran ini tidak disimpan di dalam riwayat");
        }
    }

    public static  void tampilkanRiwayat(){
        if (jumlahRiwayat == 0){
            System.out.println("Belum ada riwayat pembayaran");
            return;
        }
        double totalSemua = 0;
        for (int i=0; i<jumlahRiwayat; i++){
            System.out.println("Pembayaran Ke " + (i+1));
            riwayat[i].tampilkanRincian();
            totalSemua += riwayat[i].hitungTotal();
        }
        System.out.println("Jumlah Pembayaran   : " + jumlahRiwayat);
        System.out.println("Total Semua         : Rp. " + totalSemua);
    }

    public static boolean prosesTopUp(Akun akun, double nominalTopUp)throws NominalTidakValidException {
        boolean status = false;

        if (cekTopUp(nominalTopUp, akun.getMinTopUp())) {
            akun.setSaldo(hitungTopUp(akun.getSaldo(), nominalTopUp));
            System.out.println("Di dalam prosesTopUp: saldo diubah lewat reference akun");
            jumlahTransaksi++;
            status = true;
        } else {
            throw new NominalTidakValidException("Minimal Top-up Rp. " + akun.getMinTopUp());
        }
        return status;
    }

    // menerima object Pembayaran (bisa PembayaranLunas atau PembayaranCicilan)
    public static boolean prosesBayar(Akun akun, Pembayaran pembayaran) throws SaldoTidakCukupException {
        boolean status = false;
        System.out.println("Starting prosesBayar");
        try{
            // method yang dipanggil mengikuti jenis object-nya (polymorphism)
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
                simpanRiwayat(pembayaran);
                jumlahTransaksi++;
                status = true;
            } else {
            throw new SaldoTidakCukupException("Saldo tidak cukup! Kurang Rp. " + (jumlahBayarSekarang - akun.getSaldo()));
        }

    }finally {
            System.out.println("Leaving prosesBayar");
        }
        return status;
    }
}
