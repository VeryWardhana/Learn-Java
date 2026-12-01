package semester3;
import java.util.Scanner;

public class Diskon {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan jumlah pembelian: ");
        double pembelian = input.nextDouble();
        
        if(pembelian >= 50000){
            double diskon = pembelian * 10 / 100;
            double total = pembelian - diskon;
            
            System.out.println("Diskon : " + diskon);
            System.out.println("Total : "+ total);
        } else {
            System.out.println("Tidak mendapat diskon!!!");
            System.out.println("Total bayar = Rp " + pembelian);
        }
    }
}
