package semester3;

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

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Berapa Tamu? ");
        int n = input.nextInt();
        Tamu[] daftar = new Tamu[n];
        double[] total = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nama: ");
            String nama = input.next();
            System.out.println("1. Reguler 2. Executive 3. Premier");
            System.out.print("Pilih Kamar: ");
            int pilihan = input.nextInt();
            System.out.print("Jumlah Malam: ");
            int malam = input.nextInt();
            System.out.print("Jenis (1. Biasa 2. Member): ");
            int jenis = input.nextInt();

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
