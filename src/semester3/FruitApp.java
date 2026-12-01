package semester3;

class Fruit {
    String nama = "Buah";
    int harga = 10000;
}

class Beri extends Fruit{
    String rasa = "Manis";
}

class Anggur extends Beri{
    String warna = "Ungu";
}

public class FruitApp {
    public static void main(String[]args){
        Anggur a = new Anggur();
        a.nama = "Anggur";
        
        System.out.println("Nama : " + a.nama);
        System.out.println("Harga : " + a.harga);
        System.out.println("Rasa : " + a.rasa);
        System.out.println("Warna : " + a.warna);
    }
}
