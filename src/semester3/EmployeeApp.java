package semester3;

class Employee{
    String nama= "Karyawan";
    int gaji = 5000000;
}

class Manajer extends Employee{
    int tunjangan = 3000000;
}

class Programmer extends Employee{
    String bahasa = "Java";
}

class Security extends Employee{
    String shift = "Malam";
}

public class EmployeeApp {
    public static void main(String[]args){
        Manajer m = new Manajer();
        Programmer p = new Programmer();
        Security s = new Security();
        
        System.out.println("Manager : " + m.nama + ", gaji " + m.gaji + ", tunjangan " + m.tunjangan);
        System.out.println("Programmer : " + p.nama + ", gaji " + p.gaji + ", bahasa " + p.bahasa);
        System.out.println("Security : " + s.nama + ", gaji " + s.gaji + ", shift " + s.shift);
    }
}
