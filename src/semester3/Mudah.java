package semester3;
public class Mudah {
    private String judul;
    private String penulis;
    private int tahunterbit;
    
public Mudah(String judul, String penulis, int tahunterbit){
    this.judul = judul;
    this.penulis = penulis;
    this.tahunterbit = tahunterbit;
}

public void tampilkaninfo(){
    System.out.println("=== Data Buku ===");
    System.out.println("Judul : "+ judul);
    System.out.println("Penulis: "+ penulis);
    System.out.println("Tahun Terbit: "+tahunterbit);
    System.out.println("");
}

public static void main(String[]args){
    Mudah b1 = new Mudah ("PBO", "Bu Qori", 2024);
    Mudah b2 = new Mudah ("RPL", "Bu Sanfreni", 2025);
    
    b1.tampilkaninfo();
    b2.tampilkaninfo();
}
}
