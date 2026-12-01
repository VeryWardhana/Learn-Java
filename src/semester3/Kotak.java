package semester3;

import java.util.Scanner;

// Super Class
class BangunDatar {
    String namaBangun;
    String warna;

    void tampilInfo() {
        System.out.println("Bangun: " + namaBangun + " | Warna: " + warna);
    }
}

// Sub Class 1
class Persegi extends BangunDatar {
    double sisi;

    void hitungLuas() {
        System.out.println("Luas Persegi = " + (sisi * sisi));
    }
}

// Sub Class 2
class Segitiga extends BangunDatar {
    double alas;
    double tinggi;

    void hitungLuas() {
        System.out.println("Luas Segitiga = " + (0.5 * alas * tinggi));
    }
}

public class Kotak {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Objek Persegi
        Persegi p = new Persegi();
        p.namaBangun = "Persegi";
        System.out.print("Masukkan warna persegi : ");
        p.warna = input.nextLine();
        System.out.print("Masukkan sisi persegi  : ");
        p.sisi = input.nextDouble();
        input.nextLine(); // membersihkan enter

        // Objek Segitiga
        Segitiga s = new Segitiga();
        s.namaBangun = "Segitiga";
        System.out.print("\nMasukkan warna segitiga : ");
        s.warna = input.nextLine();
        System.out.print("Masukkan alas segitiga  : ");
        s.alas = input.nextDouble();
        System.out.print("Masukkan tinggi segitiga: ");
        s.tinggi = input.nextDouble();

        // Output
        System.out.println("\n=== HASIL ===");
        p.tampilInfo();
        p.hitungLuas();
        s.tampilInfo();
        s.hitungLuas();
    }
}