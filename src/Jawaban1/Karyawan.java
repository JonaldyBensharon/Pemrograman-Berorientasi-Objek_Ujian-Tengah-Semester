package Jawaban1;

import java.text.NumberFormat;
import java.util.Locale;

public class Karyawan {
    // atribut dari suatu objek Karyawan
    private final String id;
    private String nama;
    private String posisi;
    private String divisi;
    private double gaji;

    // Konstruktor Karyawan untuk menginstasiasi objek karyawan
    public Karyawan(String id, String nama, String posisi, String divisi, double gaji) {
        // validasi untuk memastikan data yang akan dimasukkan ke atribut bernilai valid
        if(id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID tidak boleh kosong.");
        }

        if(nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        }

        if(posisi == null || posisi.isBlank()) {
            throw new IllegalArgumentException("Posisi tidak boleh kosong.");
        }

        if(divisi == null || divisi.isBlank()) {
            throw new IllegalArgumentException("Divisi tidak boleh kosong.");
        }

        if(gaji < 0) {
            throw new IllegalArgumentException("Gaji tidak boleh bernilai negatif.");
        }

        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.divisi = divisi;
        this.gaji = gaji;
    }

    // getter untuk mendapatkan ID karyawan
    public String getId() {
        return this.id;
    }

    // getter untuk mendapatkan nama karyawan
    public String getNama() {
        return this.nama;
    }

    // getter untuk mendapatkan posisi karyawan
    public String getPosisi() {
        return this.posisi;
    }

    // setter untuk mendapatkan posisi karyawan
    public void setPosisi(String posisi) {
        if(posisi == null || posisi.isBlank()) {
            throw new IllegalArgumentException("Posisi tidak boleh kosong.");
        }
        this.posisi = posisi;
    }

    // getter untuk mendapatkan divisi karyawan
    public String getDivisi() {
        return this.divisi;
    }

    // getter untuk mendapatkan gaji karyawan
    public double getGaji() {
        return this.gaji;
    }

    // setter untuk mendapatkan gaji karyawan
    public void setGaji(double gaji) {
        if (gaji < 0) {
            throw new IllegalArgumentException("Gaji tidak boleh bernilai negatif.");
        }
        this.gaji = gaji;
    }
}
