package Inheritance;
public class AkunPremium extends Akun {
    
    public AkunPremium(String NamaPemilik, String NomorAkun, double Saldo){
        super(NamaPemilik, NomorAkun, Saldo);
    }

    @Override 
    public double getMinTopUp(){
        return 5000;
    }
    
    @Override 
    public double hitungCashback(double nominalBayar){
        return nominalBayar * 1/100;
    }

    @Override 
    public String getJenisAkun(){
        return "Premium";
    }
}
