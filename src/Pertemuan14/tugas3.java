package Pertemuan14;

import java.util.Scanner;

public class tugas3 {
    static Scanner input = new Scanner(System.in);
    static int[][] inputData(int layanan, int jumlahHari, String[] nama, int[] harga) {
        int[][] data = new int[layanan][jumlahHari];
        for (int i = 0; i < layanan; i++) {
            System.out.println("\nLayanan ke-" + (i + 1));
            System.out.print("Nama layanan: ");
            nama[i] = input.nextLine();
            System.out.print("Harga per kg: Rp");
            harga[i] = input.nextInt();
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat Hari ke-" + (j + 1) + ": ");
                data[i][j] = input.nextInt();
            }
            input.nextLine();
        }
        return data;
    }
    static void tampilData(int[][] data, String[] nama, int jumlahHari) {
        System.out.println("\n=== TABEL REKAP LAUNDRY ===");
        System.out.printf("%-20s", "Layanan");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%12s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-20s", nama[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf("%12d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    static void layananTerbanyak(int[][] data, String[] nama) {
        int terbesar = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, terbesar)) {
                terbesar = i;
            }
        }
        System.out.println("\nLayanan terlaris: " + nama[terbesar]);
        System.out.println("Total berat: " + totalPerLayanan(data, terbesar) + " kg");
    }
    static int hariTersibuk(int[][] data) {
        int hariTerbesar = 0;
        int totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > totalTerbesar) {
                totalTerbesar = total;
                hariTerbesar = j;
            }
        }
        return hariTerbesar;
    }
    static void hitungPendapatan(int[][] data, String[] nama, int[] harga) {
        double totalPendapatan = 0;
        System.out.println("\n=== PENDAPATAN ===");
        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            double pendapatan = totalBerat * harga[i];
            System.out.printf("%s: Rp%.0f%n", nama[i], pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.printf("Total pendapatan seluruh layanan: Rp%.0f%n", totalPendapatan);
    }
    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();
        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah harus lebih dari 0.");
            input.close();
            return;
        }
        input.nextLine();
        String[] nama = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = inputData(jumlahLayanan, jumlahHari, nama, harga);
        tampilData(data, nama, jumlahHari);
        System.out.println("\n=== TOTAL PER LAYANAN ===");
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println(nama[i] + ": " + totalPerLayanan(data, i) + " kg");
        }
        layananTerbanyak(data, nama);
        int hari = hariTersibuk(data);
        System.out.println("\nHari tersibuk: Hari ke-" + (hari + 1));
        hitungPendapatan(data, nama, harga);
        input.close();
    }
}