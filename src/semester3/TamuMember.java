package semester3;

public class TamuMember extends Tamu {

    private String kodeMember;

    public TamuMember(String nama, int jumlahMalam, String kodeMember) {
        super(nama, jumlahMalam);
        this.kodeMember = kodeMember;
    }

    public String getKodeMember() {
        return kodeMember;
    }

    @Override
    public double getDiskon() {
        return 0.05;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Tamu member: " + getNama() + " (" + kodeMember + ")");
    }
}
