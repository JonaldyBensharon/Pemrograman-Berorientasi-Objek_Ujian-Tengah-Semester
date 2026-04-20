package Jawaban2;

import static java.lang.System.out;
import java.text.NumberFormat;
import java.util.Locale;

public class Kendaraan {
    private String jenis;
    private int durasi;
    private double biayaParkir;

    public Kendaraan(String jenis) {
        this.jenis = jenis;
        if(this.jenis.equals("SEPEDA MOTOR")) {
            this.biayaParkir = 2000;
        } else if(this.jenis.equals("MOBIL")) {
            this.biayaParkir = 5000;
        } else {
            this.biayaParkir = 10000;
        }
    }

    public void setDurasi(int durasi) {
        if(durasi < 0) {
            throw new IllegalArgumentException("Durasi parkir tidak boleh negatif.\n");
        }
        this.durasi = durasi;
    }

    public void setDurasi(int jamMasuk, int jamKeluar) {
        if (jamMasuk < 0 || jamMasuk > 23 || jamKeluar < 0 || jamKeluar > 23) {
            throw new IllegalArgumentException("Input waktu yang valid adalah dari 0 sampai 23.\n");
        }

        if(jamMasuk > jamKeluar) {
            this.durasi = (24 - jamMasuk) + jamKeluar;
        } else {
            this.durasi = jamKeluar - jamMasuk;
        }
    }

    public double hitungBiayaParkir() {
        if(this.durasi > 5) {
            return this.durasi * this.biayaParkir * 0.9;
        } else {
            return this.durasi * this.biayaParkir;
        }
    }

    private String formatRupiah(double nilai) {
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        formatRupiah.setMaximumFractionDigits(0);
        return formatRupiah.format(nilai);
    }

    public void tampilkanInfo() {
        out.println("\n* * * * * * * * * * Rincian Biaya Parkir * * * * * * * * * *");
        out.println("Jenis kendaraan  : " + this.jenis);
        out.println("Durasi parkir    : " + this.durasi + " jam");
        out.println("Biaya parkir     : " + this.formatRupiah(hitungBiayaParkir()));
    }
}
