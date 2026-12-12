package Pertemuan15;

import java.util.Scanner;

public class tugas3 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nama,status;
        double kuis, uts, uas;
        double[] tugas = new double[5];
        double totalTugas,NA,rataTugas;
        char tambah;
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        System.out.println("=== REKAP NILAI MAHASISWA ===");
        do {
            System.out.println("Mahasiswa ke-" + (jumlahMahasiswa + 1));
            System.out.print("Masukkan nama mahasiswa: ");
            nama = sc.nextLine();

            kuis = inputNilai(sc, "Kuis");
            uts = inputNilai(sc, "UTS");
            uas = inputNilai(sc, "UAS");
            totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                tugas[i] = inputNilai(sc, "Tugas ke-" + (i + 1));
                totalTugas += tugas[i];
            }
            rataTugas = totalTugas / 5;
            NA = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(NA);
            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.println("\n=== HASIL NILAI MAHASISWA ===");
            System.out.println("Nama mahasiswa  : " + nama);
            System.out.println("Nilai Kuis      : " + kuis);
            System.out.println("Nilai UTS       : " + uts);
            System.out.println("Nilai UAS       : " + uas);
            System.out.println("Rata-rata Tugas : " + rataTugas);
            System.out.println("Nilai Akhir     : " + NA);
            System.out.println("Status          : " + status);
            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.next().charAt(0);
            sc.nextLine();
        } while (tambah == 'y' || tambah == 'Y');

        System.out.println("\n=== REKAP AKHIR MAHASISWA ===");
        System.out.println("Jumlah mahasiswa      : " + jumlahMahasiswa);
        System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus    : " + jumlahTidakLulus);
        System.out.println("\nProgram selesai.");
        sc.close();
    }
    static double hitungNilaiAkhir(double kuis,double uts,double uas,double rataTugas) {
        double NA = (0.35 * kuis)
                  + (0.15 * uts)
                  + (0.30 * uas)
                  + (0.20 * rataTugas);
        return NA;
    }

    static String tentukanStatus(double NA) {
        if (NA > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    static double inputNilai(Scanner input, String keterangan) {
        double nilai;
        do {
            System.out.print("Masukkan nilai " + keterangan + " (0-100): ");
            nilai = input.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }
}