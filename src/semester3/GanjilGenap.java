package semester3;
import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan nilai: ");
        int nilai = input.nextInt();
        
        if(nilai % 2 == 0){
            System.out.println("Nilai tersebut genap");
        } else {
            System.out.println("Nilai tersebut ganjil");
        }
    }
}
