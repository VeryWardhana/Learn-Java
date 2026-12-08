package semester3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TiketHotel {

    static int tentukanHarga(int pilihan) {
        return switch (pilihan) {
            case 1 -> 300000;   // Reguler
            case 2 -> 500000;   // Executive
            case 3 -> 900000;   // Premier
            default -> 0;
        };
    }

    static double hitungTotal(int harga, int malam) {
        double total = harga * malam;
        if (malam >= 3) {
            total = total - (total * 0.1);
        }
        return total;
    }
    
    static int bacaAngka(Scanner input, String pesan, int min, int max) {
        while (true){
            try {
                System.out.print(pesan);
                int angka = input.nextInt();
                
                if (angka < min || angka > max){
                    throw new IllegalArgumentException("Angka harus antara " + min + " sampai " + max + "!");
                }
                return angka; // valid, keluar dari perulangan
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                input.nextLine(); // buang input yg salah
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = bacaAngka(input, "Berapa Tamu? ", 1, 100);
        Tamu[] daftar = new Tamu[n];
        double[] total = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nama: ");
            String nama = input.next();
            System.out.println("1. Reguler 2. Executive 3. Premier");
            int pilihan = bacaAngka(input, "Pilih Kamar: ", 1, 3);
            int malam = bacaAngka(input, "Jumlah Malam: ", 1, 365);
            int jenis = bacaAngka(input, "Jenis (1. Biasa 2. Member): ", 1, 2);

            if (jenis == 2) {
                System.out.print("Kode Member: ");
                daftar[i] = new TamuMember(nama, malam, input.next());
            } else {
                daftar[i] = new Tamu(nama, malam);
            }

            total[i] = hitungTotal(tentukanHarga(pilihan), malam);
            total[i] = total[i] - (total[i] * daftar[i].getDiskon());
        }

        System.out.println();

        for (int i = 0; i < n; i++) {
            daftar[i].tampilkanInfo();  // polymorph
            System.out.println("Total: Rp" + total[i]);
        }
    }
}
