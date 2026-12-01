package semester3;
import java.util.Scanner;

public class BilanganTerbesar {
public static void main(String[] args) {
    Scanner input = new Scanner (System.in);
    
    System.out.print("Masukan nilai pertama : ");
    int nilai1 = input.nextInt();
    
    System.out.print("Masukan nilai kedua : ");
    int nilai2 = input.nextInt();
    
    if(nilai1 > nilai2){
            System.out.println("Bilangan terbesar adalah : " + nilai1);
        } else {
             System.out.println("Bilangan terbesar adalah : " + nilai2);
            }
        }
    }    
