package semester3;
public class Sedang {
    private String nim;
    private String nama;
    private int nilaiTugas;
    private int nilaiUTS;
    private int nilaiUAS;

    public Sedang(String nim, String nama, int tugas, int uts, int uas) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(tugas);
        setNilaiUTS(uts);
        setNilaiUAS(uas);
    }

    public String getNim() { 
        return nim; 
    }
    public String getNama() { 
        return nama; 
    }
    public int getNilaiTugas() { 
        return nilaiTugas; 
    }
    public int getNilaiUTS() { 
        return nilaiUTS; 
    }
    public int getNilaiUAS() { 
        return nilaiUAS; 
    }

    public void setNilaiTugas(int nilai) {
        if (nilai >= 0 && nilai <= 100) nilaiTugas = nilai;
        else System.out.println("Nilai Tugas ditolak (harus 0-100)");
    }

    public void setNilaiUTS(int nilai) {
        if (nilai >= 0 && nilai <= 100) nilaiUTS = nilai;
        else System.out.println("Nilai UTS ditolak ");
    }

    public void setNilaiUAS(int nilai) {
        if (nilai >= 0 && nilai <= 100) nilaiUAS = nilai;
        else System.out.println("Nilai UAS ditolak ");
    }

    public double hitungNilaiAkhir() {
        return nilaiTugas * 0.3 + nilaiUTS * 0.3 + nilaiUAS * 0.4;
    }

    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) return "LULUS";
        else return "TIDAK LULUS";
    }

    public void tampilkanData() {
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Nilai Tugas  : " + nilaiTugas);
        System.out.println("Nilai UTS    : " + nilaiUTS);
        System.out.println("Nilai UAS    : " + nilaiUAS);
        System.out.println();
        System.out.printf("Nilai Akhir  : %.2f%n", hitungNilaiAkhir());
        System.out.println("Status       : " + tentukanStatus());
    }
}

