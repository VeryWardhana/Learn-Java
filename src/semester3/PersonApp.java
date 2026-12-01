package semester3;

class Orang {
    String nama = "Orang";
    int umur = 20;
}

class Mahasiswa extends Orang {
    String jurusan = "Sistem Informasi";
}

class Lab extends Mahasiswa {
    String lab = "Lab Pemrograman";
}

public class PersonApp {
    public static void main(String[]args){
        Lab a = new Lab();
        a.nama = "Very";
        
        System.out.println("Nama : " + a.nama);
        System.out.println("Umur : " + a.umur);
        System.out.println("Jurusan : " + a.jurusan);
        System.out.println("Lab : " + a.lab);
    }
}
