package Jawaban2;

import java.util.InputMismatchException;
import java.util.Scanner;
import static java.lang.System.out;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int jumlahKendaraan = 0;
        double totalBiaya = 0;
        String pilihan = "";

        out.println("\n* * * * * * * * * * Program Perhitungan Biaya Parkir * * * * * * * * * * *");
        do {
            String jenis;
            while(true) {
                out.print("\nJenis kendaraan (Mobil/Truk/Sepeda Motor) : ");
                jenis = scanner.nextLine().toUpperCase();

                if(jenis.equals("MOBIL") || jenis.equals("TRUK")|| jenis.equals("SEPEDA MOTOR")) {
                    break;
                } else {
                    out.println("Input jenis kendaraan tidak valid. Silakan input kembali jenis kendaraan.");
                }
            }
            Kendaraan K = new Kendaraan(jenis);

            String cara;
            while(true) {
                out.print("Cara input durasi parkir (Manual/Time)    : ");
                cara = scanner.nextLine().toUpperCase();
                if(cara.equals("MANUAL") || cara.equals("TIME")) {
                    break;
                } else {
                    out.println("Input tidak valid. Silakan masukkan kembali cara input durasi parkir.\n");
                }
            }

            int durasi;
            if (cara.equals("MANUAL")) {
                while(true) {
                    try {
                        out.print("Masukkan durasi parkir dalam jam          : ");
                        durasi = Integer.parseInt(scanner.nextLine());
                        K.setDurasi(durasi);
                        break;
                    } catch (NumberFormatException e) {
                        out.println("Input harus berupa angka lebih dari atau sama dengan 0.\n");
                    } catch (IllegalArgumentException e) {
                        out.println(e.getMessage());
                    }
                }
            } else {
                while(true) {
                    try {
                        out.print("Jam masuk parkiran (0 sampai 23)          : ");
                        int jamMasuk = Integer.parseInt(scanner.nextLine());
                        out.print("Jam keluar parkiran (0 sampai 23)         : ");
                        int jamKeluar = Integer.parseInt(scanner.nextLine());
                        K.setDurasi(jamMasuk, jamKeluar);
                        break;
                    } catch (NumberFormatException e) {
                        out.println("Input jam harus berupa angka dari 0 sampai 23.\n");
                    } catch (IllegalArgumentException e) {
                        out.println(e.getMessage());
                    }
                }
            }

            K.tampilkanInfo();
            jumlahKendaraan++;
            totalBiaya += K.hitungBiayaParkir();

            out.println("\nSilakan masukkan 1 bila ada kendaraan lain yang ingin ditambah dan 2 atau karakter lainnya untuk menghentikan perhitungan.");
            out.print("Masukkan pilihan : ");
            pilihan = scanner.nextLine();

        } while (pilihan.equals("1"));

        out.println("\n* * * * * * * * * * Rangkuman Perhitungan * * * * * * * * * *");
        out.println("Total Kendaraan    : " + jumlahKendaraan + " unit");
        out.println("Total Biaya Parkir : Rp" + totalBiaya);
        out.println("\nTerima kasih karena telah menggunakan program ini.");
    }
}
