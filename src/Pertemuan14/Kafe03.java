package Pertemuan14;

import java.util.Scanner;

public class Kafe03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         Menu("Andi", true, 15);
        
        int totalBayar = 0;
        int pilihanMenu;
        int banyakItem;

        while (true) {
            System.out.print("\nMasukkan nomor menu (0 untuk selesai): ");
            pilihanMenu = sc.nextInt();

            if (pilihanMenu == 0) {
                break;
            }

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item: ");
            banyakItem = sc.nextInt();

            if (banyakItem <= 0) {
                System.out.println("Jumlah item tidak valid");
                continue;
            }

            int subtotal = hitungTotalHarga03(pilihanMenu, banyakItem);

            totalBayar += subtotal;

            System.out.println("Subtotal: Rp " + subtotal);
        }

        System.out.println("Total harga untuk pesanan anda: Rp" + totalBayar);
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

    public static int hitungTotalHarga03(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu-1] * banyakItem;
        return hargaTotal;
    }
}
