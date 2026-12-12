package Pertemuan15;

import java.util.Scanner;

public class tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalPerHari = new int[5];
        System.out.println("\n=== INPUT DATA PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("Pegawai ke-" + (i + 1));
            System.out.print("Nama pegawai: ");
            nama[i] = sc.nextLine();

            int totalJam = 0;

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        totalPerHari[j] += jam;
                        totalJam += jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();
        }
        System.out.println("\n=== REKAP JAM KERJA PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);
            System.out.println("Nama pegawai     : " + nama[i]);
            System.out.println("Total jam kerja  : " + totalJam);
            System.out.println("Jam terbanyak    : " + terbanyak);
            System.out.println("Status           : " + status);
        }
        System.out.println("\n=== TOTAL JAM KERJA PER HARI ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + " : " + totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam tertinggi: Hari ke-" + (hariTertinggi + 1));
        System.out.println("Total jam: " + totalPerHari[hariTertinggi]);
    }

    static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int j = 1; j < 5; j++) {
            if (jamKerja[j] > terbanyak) {
                terbanyak = jamKerja[j];
            }
        }
        return terbanyak;
    }

    static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }   
}