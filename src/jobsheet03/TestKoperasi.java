package jobsheet03;

public class TestKoperasi {
    public static void main(String[] args) {
        Anggota donny = new Anggota("111333444", 
                                    "Donny", 
                                    5000000);

        System.out.println("Nama Anggota: " + donny.getNama());
        System.out.println("Limit Pinjaman: " + donny.getLimitPinjaman());
        System.out.println();

        donny.pinjam(4000000);  

        donny.angsur(200000);  

        donny.angsur(500000);   
        donny.angsur(1000000);  
        donny.angsur(2500000);  
    }
}