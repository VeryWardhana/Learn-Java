package semester3;

class Pelanggan {
    String nama;
    int malam;
    
    double hitungTotal(int harga){
        return harga * malam;
    }
}

class PelangganMember extends Pelanggan {
    String kode;
    
    @Override
    double hitungTotal(int harga){
        double total = super.hitungTotal(harga);
        return total - (total * 0.05);
    }
}

public class Inheritance {
    public static void main(String[]args){
        Pelanggan p1 = new Pelanggan();
        p1.nama = "Peri";
        p1.malam = 3;
        System.out.println(p1.nama + "bayar Rp. " + p1.hitungTotal(400000));
        
        PelangganMember p2 = new PelangganMember();
        p2.nama = "Jafa";
        p2.malam = 3;
        p2.kode = "M001";
        System.out.println(p2.nama + " bayar Rp. " + p2.hitungTotal(400000));
    }
}