package Inheritance;
public class Pembayaran {
    private double Nominal;

    public Pembayaran(double Nominal){
        this.Nominal = Nominal;
    }
    public double getNominal(){
        return Nominal;
    }
    
    public double hitungTotal(){
        return Nominal;
    }

    public double hitungBayarSekarang(){
        return hitungTotal();
    }

    public boolean dapatCashback(){
        return true;
    }

    public String getJenisPembayaran(){
        return "Umum";
    }

    public void tampilkanRincian(){
        System.out.println("Jenis Pembayaran    : " + getJenisPembayaran());
        System.out.println("Nominal             : " + Nominal);
        System.out.println("Total               : " + hitungTotal());
    }
    
}
