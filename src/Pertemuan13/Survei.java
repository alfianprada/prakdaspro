package Pertemuan13;

import java.util.Scanner;

public class Survei {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] jawaban = new int[10][6];

        int totalKeseluruhan = 0;

        System.out.println("=== SURVEI KEPUASAN PELANGGAN ===");
        System.out.println("Masukkan jawaban antara 1 sampai 5.");

        for (int i = 0; i < jawaban.length; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < jawaban[i].length; j++) {
                int nilai;

                do {
                    System.out.print("Pertanyaan ke-" + (j + 1)
                            + ": ");
                    nilai = sc.nextInt();

                    if (nilai < 1 || nilai > 5) {
                        System.out.println(
                                "Jawaban harus antara 1 sampai 5!");
                    }
                } while (nilai < 1 || nilai > 5);

                jawaban[i][j] = nilai;
                totalKeseluruhan += nilai;
            }
        }

        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");

        for (int i = 0; i < jawaban.length; i++) {
            int totalResponden = 0;

            for (int j = 0; j < jawaban[i].length; j++) {
                totalResponden += jawaban[i][j];
            }

            double rataRata = (double) totalResponden
                    / jawaban[i].length;

            System.out.printf("Responden ke-%d: %.2f%n",
                    (i + 1), rataRata);
        }

        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");

        for (int j = 0; j < jawaban[0].length; j++) {
            int totalPertanyaan = 0;

            for (int i = 0; i < jawaban.length; i++) {
                totalPertanyaan += jawaban[i][j];
            }

            double rataRata = (double) totalPertanyaan
                    / jawaban.length;

            System.out.printf("Pertanyaan ke-%d: %.2f%n",
                    (j + 1), rataRata);
        }

        double rataRataKeseluruhan = (double) totalKeseluruhan
                / (jawaban.length * jawaban[0].length);

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.printf("Rata-rata seluruh survei: %.2f%n",
                rataRataKeseluruhan);

        sc.close();
    }
}
