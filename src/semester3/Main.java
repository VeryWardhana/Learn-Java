package semester3;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM  : ");
        String nim = input.nextLine();
        System.out.print("Masukkan Nama : ");
        String nama = input.nextLine();
        System.out.print("Nilai Tugas   : ");
        int tugas = input.nextInt();
        System.out.print("Nilai UTS     : ");
        int uts = input.nextInt();
        System.out.print("Nilai UAS     : ");
        int uas = input.nextInt();

        Sedang Nilai = new Sedang(nim, nama, tugas, uts, uas);
        System.out.println();
        Nilai.tampilkanData();
    }
}