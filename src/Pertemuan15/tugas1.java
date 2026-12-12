package Pertemuan15;

import java.util.Scanner;

public class tugas1 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;
        double rataRata;
        String status;

        System.out.println("=== EVALUASI KECEPATAN INTERNET ===");
        for (int i = 0; i < 5; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            } else if (hasilUji[i] < 0) {
                System.out.println("Nilai tidak boleh negatif!");
                i--;
            }
        }
        rataRata = hitungRataRata(hasilUji, jumlahGagal);
        status = tentukanStatus(rataRata);
        System.out.println("\n=== HASIL EVALUASI ===");
        System.out.println("Jumlah uji gagal : " + jumlahGagal);
        System.out.println("Rata-rata        : " + rataRata + " Mbps");
        System.out.println("Status           : " + status);
    }

    static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double totalKecepatan = 0;
        int jumlahBerhasil = 5 - jumlahGagal;
        for (int i = 0; i < 5; i++) {
            if (hasilUji[i] != 0) {
                totalKecepatan += hasilUji[i];
            }
        }
        if (jumlahBerhasil == 0) {
            return 0;
        }
        return totalKecepatan / jumlahBerhasil;
    }

    static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }
}
