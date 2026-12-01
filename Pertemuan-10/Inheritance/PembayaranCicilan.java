package Inheritance;
public class PembayaranCicilan extends Pembayaran{
    private static final double BungaPerBulan = 2;

    private int tenor;

    public PembayaranCicilan (double Nominal, int tenor){
        super(Nominal);
        this.tenor = tenor;
    }

    public int getTenor(){
        return tenor;
    }

    public double hitungBunga(){
        return getNominal() * BungaPerBulan / 100 * tenor;
    }

    public double hitungCicilanPerBulan(){
        return Math.round(hitungTotal() / tenor * 100) / 100.0;
    }

    @Override 
    public double hitungTotal(){
        return getNominal() + hitungBunga();
    }

    @Override 
    public double hitungBayarSekarang(){
        return hitungCicilanPerBulan();
    }

    @Override 
    public boolean dapatCashback(){
        return false;
    }

    @Override 
    public String getJenisPembayaran(){
        return "Cicilan " + tenor + " Bulan";
    }

    @Override 
    public void tampilkanRincian(){
        System.out.println("Jenis Pembayaran    : " + getJenisPembayaran());
        System.out.println("Nominal             : " + getNominal());
        System.out.println("Bunga (" + BungaPerBulan + "%/Bulan)  : Rp. " +hitungBunga());
        System.out.println("Total bayar         : " + hitungTotal());
        System.out.println("Cicilan/Bulan       : " + hitungCicilanPerBulan());
        System.out.println("Sisa setelah cicilan 1 : Rp. " + Math.round(hitungTotal() - hitungCicilanPerBulan()) * 100 /100.0);
    }


    
}
