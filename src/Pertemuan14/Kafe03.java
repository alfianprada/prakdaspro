package Pertemuan14;

import java.util.Scanner;

public class Kafe03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String namaPelanggan;
        char pilihan;
        int jamKunjung;

        System.out.print("Nama Pelanggan: ");
        namaPelanggan = sc.nextLine();
        System.out.print("Apakah sebuah member?(y/n): ");
        pilihan = sc.next().charAt(0);

        boolean isMember = (pilihan == 'y' || pilihan == 'Y');

        System.out.print("Berapakah jam kunjung anda (0-23): ");
        jamKunjung = sc.nextInt();
        Menu(namaPelanggan,isMember,jamKunjung);
    }

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (jamKunjung >= 14 && jamKunjung <=16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silahkan pilih menu yang anda inginkan.");
    }
}
