package jobsheet03;

public class Anggota {
    private String noKtp;
    private String nama;
    private int limitPinjaman;
    private int jumlahPinjaman;

    public Anggota(String noKtp, String nama, int limitPinjaman) {
        this.noKtp = noKtp;
        this.nama = nama;
        this.limitPinjaman = limitPinjaman;
        this.jumlahPinjaman = 0;
    }

    public String getNoKtp() {
        return noKtp;
    }

    public String getNama() {
        return nama;
    }

    public int getLimitPinjaman() {
        return limitPinjaman;
    }

    public int getJumlahPinjaman() {
        return jumlahPinjaman;
    }

    public void pinjam(int uang) {
        System.out.println("Meminjam uang " + uang + "...");
        if (jumlahPinjaman + uang > limitPinjaman) {
            System.out.println("Maaf, jumlah pinjaman melebihi limit.");
        } else {
            jumlahPinjaman += uang;
            System.out.println("Jumlah pinjaman saat ini: " + jumlahPinjaman);
        }
        System.out.println();
    }

    public void angsur(int uang) {
        System.out.println("Membayar angsuran " + uang + "...");
        int minimal = (int) (0.1 * jumlahPinjaman);

        if (uang < minimal) {
            System.out.println("Maaf, angsuran harus minimal 10% dari jumlah pinjaman (" + minimal + ")");
        } else {
            jumlahPinjaman -= uang;
            if (jumlahPinjaman < 0) {
                jumlahPinjaman = 0;
            }
            System.out.println("Jumlah pinjaman saat ini: " + jumlahPinjaman);
        }
        System.out.println();
    }
}