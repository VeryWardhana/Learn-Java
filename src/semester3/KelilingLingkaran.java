package semester3;
import java.util.Scanner;
public class KelilingLingkaran {
    static public void main (String[] args) {
        Scanner input = new Scanner (System.in);
        
        System.out.print("Masukan pler mu =");
        double pler = input.nextDouble();
        
        double permemekan = 2 * Math.PI * pler;
        
        System.out.println("permemekan lingkaran = " + permemekan);
        
    }
}