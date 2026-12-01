package semester3;
import java.util.Scanner;

public class Kasir {

    static double hitungBayar(int total, int member) {
        if (member == 1) {
            return total - (total * 0.25); 
        } else {
            return total; 
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Harga barang : ");
        int harga = input.nextInt();

        System.out.print("Jumlah       : ");
        int jumlah = input.nextInt();

        System.out.print("Member? (1 = Ya, 2 = Tidak) : ");
        int member = input.nextInt();

        int total = harga * jumlah;
       
        if (member == 1 || member == 2){
        double bayar = hitungBayar (total, member);
        System.out.println("\nTotal    : Rp" + total);
        System.out.println("Bayar    : Rp" + bayar);
    } else {
            System.out.println("Pilihan Tidak Valid");
        }
    }
}