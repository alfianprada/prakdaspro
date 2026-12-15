package Pertemuan14;

import java.util.Scanner;

public class tugas1 {
    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }
    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }
    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }
    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        do {
            System.out.println("\n=== MENU BANGUN RUANG ===");
            System.out.println("1. Volume Tabung");
            System.out.println("2. Luas Permukaan Tabung");
            System.out.println("3. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            if (pilihan >= 1 && pilihan <= 3) {
                System.out.print("Masukkan jari-jari: ");
                double r = input.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double t = input.nextDouble();
                switch (pilihan) {
                    case 1:
                        System.out.printf("Volume Tabung: %.2f%n",
                                volumeTabung(r, t));
                        break;
                    case 2:
                        System.out.printf("Luas Permukaan Tabung: %.2f%n",
                                luasPermukaanTabung(r, t));
                        break;
                    case 3:
                        System.out.printf("Volume Kerucut: %.2f%n",
                                volumeKerucut(r, t));
                        break;
                }
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak tersedia!");
            }
        } while (pilihan != 0);
        System.out.println("Program selesai.");
        input.close();
    }
}
