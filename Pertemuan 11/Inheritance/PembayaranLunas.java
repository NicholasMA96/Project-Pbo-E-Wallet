package Inheritance;
public class PembayaranLunas extends Pembayaran {
    public PembayaranLunas(double Nominal){
        super(Nominal);
    }

    @Override 
    public String getJenisPembayaran(){
        return "Langsung Lunas";
    }
    
}
