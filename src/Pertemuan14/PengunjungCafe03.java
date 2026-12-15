package Pertemuan14;

public class PengunjungCafe03 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int nilai : harga) {
            total += nilai;
        }
        return total;
    }
    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        System.out.println();
        System.out.println("Total 1 barang: Rp" + hitungTotalBelanja(10000));
        System.out.println("Total 3 barang: Rp" + hitungTotalBelanja(10000, 15000, 20000));
        System.out.println("Total 5 barang: Rp" + hitungTotalBelanja(10000, 15000, 20000, 25000, 30000));
    }
}
