package semester3;

public class Tamu {

    private String nama;
    private int jumlahMalam;

    public Tamu(String nama, int jumlahMalam) {
        this.nama = nama;
        this.jumlahMalam = jumlahMalam;
    }

    public String getNama() {
        return nama;
    }

    public int getJumlahMalam() {
        return jumlahMalam;
    }

    public double getDiskon() {
        return 0.0;
    }

    public void tampilkanInfo() {
        System.out.println("Tamu biasa: " + nama);
    }
}
