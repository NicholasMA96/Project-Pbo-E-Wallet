package Inheritance;
public class Akun {
    private String NamaPemilik;
    private String NomorAkun;
    private double Saldo;

    public Akun(String NamaPemilik, String NomorAkun, double Saldo) {
        this.NamaPemilik = NamaPemilik;
        this.NomorAkun = NomorAkun;
        setSaldo(Saldo);
    }

    public String getNamaPemilik(){
        return NamaPemilik;
    }

    public String getNomorAkun(){
        return NomorAkun;
    }

    public double getSaldo(){
        return Saldo;
    }

    public void setNamaPemilik(String NamaPemilik){
        this.NamaPemilik = NamaPemilik;
    }

    public void setNomorAkun(String NomorAkun){
        this.NomorAkun = NomorAkun;
    }

    public void setSaldo(double Saldo){
        if (Saldo >= 0){
            this.Saldo = Saldo;
        }
    }

    public double getMinTopUp(){
        return 10000;
    }

    public double hitungCashback(double nominalBayar){
        return 0;
    }

    public String getJenisAkun(){
        return "Reguler";
    }

    
}
