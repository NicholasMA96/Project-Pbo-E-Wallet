package Main;
import java.util.Scanner;
import java.util.InputMismatchException;

import Function.Ewallet;
import Inheritance.Akun;
import Inheritance.AkunPremium;
import Inheritance.Pembayaran;
import Inheritance.PembayaranCicilan;
import Inheritance.PembayaranLunas;
public class Project_pbo {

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
            Ewallet.tampilkanMenu();

            try{
                kodefitur = input.nextInt();
    
                switch (kodefitur) {
                    case 1:
                        Ewallet.lihatInfo(akun);
                        break;
                    
                    case 2:
                        System.out.print("Nominal Top-Up : Rp");
                        nominalTopUp = input.nextDouble();
                        try{
                            statusTransaksi = Ewallet.prosesTopUp(akun, nominalTopUp);
                        } catch (Ewallet.NominalTidakValidException e) {
                            System.out.println(e.getMessage());
                            statusTransaksi = false;
                        }
                        Ewallet.tampilkanHasil(statusTransaksi, akun.getSaldo());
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
                            // child 1: bayar langsung lunas
                            pembayaran = new PembayaranLunas(nominalBayar);
                        } else if (metodeBayar == 2) {
                            System.out.print("Tenor (3/6/12 bulan) : ");
                            tenor = input.nextInt();
                            if (tenor == 3 || tenor == 6 || tenor == 12) {
                                // child 2: bayar nyicil + bunga
                                pembayaran = new PembayaranCicilan(nominalBayar, tenor);
                            } else {
                                System.out.println("Tenor tidak tersedia!");
                            }
                        } else {
                            System.out.println("Metode tidak tersedia!");
                        }
    
                        // variabel bertipe Pembayaran bisa menampung object child-nya
                        if (pembayaran != null) {
                            try{
                                statusTransaksi = Ewallet.prosesBayar(akun, pembayaran);
                            } catch (Ewallet.SaldoTidakCukupException e){
                                System.out.println(e.getMessage());
                                statusTransaksi = false;
                            }
                            Ewallet.tampilkanHasil(statusTransaksi, akun.getSaldo());
                        }
                        break;
    
                    case 4:
                        Ewallet.tampilkanRiwayat();
                        break;
    
    
                    case 0:
                        System.out.println("Terima Kasih, " + akun.getNamaPemilik());
                        break;
    
                    default:
                        System.out.println("Menu Tidak Tersedia!");
                    }
                    System.out.println();

            } catch (InputMismatchException e){
                System.out.println("Input Harus Berupa Angka!");
                input.nextLine();
                kodefitur = -1;
            }
            System.out.println();
        }while (kodefitur != 0);
       
        input.close();
    }

}