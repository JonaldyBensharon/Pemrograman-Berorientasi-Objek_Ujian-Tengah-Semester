package Jawaban1;

import java.util.List;
import java.util.ArrayList;

public class Perusahaan {
    private List<Karyawan> daftarKaryawan;
    // idCounter untuk membuat id yang otomatis bertambah untuk setiap karyawan yang terdata untuk memastikan tidak ada karyawan yang memiliki ID yang sama
    private int idCounter;

    // Konstruktor perusahaan untuk menginstasiasi objek Perusahaan yang idCounter karyawan pertamanya adalah 1
    public Perusahaan() {
        this.daftarKaryawan = new ArrayList<>();
        this.idCounter = 1;
    }

    // Pembuatan ID baru untuk setiap karyawan yang ditambahkan
    public String buatId() {
        return "K" + idCounter++;
    }

    // Pencarian karyawan menggunakan ID
    public Karyawan pencarianById(String id) {
        for(Karyawan k : daftarKaryawan) {
            if(k.getId().equals(id)) {
                return k;
            }
        }
        return null;
    }

    // Penambahan karyawan
    public Karyawan tambahKaryawan(String nama, String posisi, String divisi, double gaji) {
        // Pembuatan id untuk karyawan yang baru ditambahkan
        String id = buatId();
        Karyawan karyawan = new Karyawan(id, nama, posisi, divisi, gaji);
        daftarKaryawan.add(karyawan);
        return karyawan;
    }

    // Metode penghapusan karyawan dari daftar karyawan menggunakan ID
    public void hapusKaryawan(String id) {
        Karyawan k = pencarianById(id);
        if(k == null) {
            throw new IllegalArgumentException(("Karyawan dengan ID tersebut tidak ditemukan."));
        }
        daftarKaryawan.remove(k);
    }

    // Metode pengubahan posisi/jabatan dari karyawan
    public void ubahPosisi(String id, String posisi) {
        Karyawan k = pencarianById(id);
        if(k == null) {
            throw new IllegalArgumentException(("Karyawan dengan ID tersebut tidak ditemukan."));
        }
        k.setPosisi(posisi);
    }

    // Metode pengubahan/pembaruan gaji karyawan
    public void ubahGaji(String id, double gaji) {
        Karyawan k = pencarianById(id);
        if(k == null) {
            throw new IllegalArgumentException(("Karyawan dengan ID tersebut tidak ditemukan."));
        }
        k.setGaji(gaji);
    }

    public List<Karyawan> getSemuaKaryawan() {
        return new ArrayList<>(daftarKaryawan);
    }

    // Metode cariKaryawan untuk menemukan karyawan yang sesuai dengan keyword yang dimasukkan
    public List<Karyawan> cariKaryawan(String keyword) {
        List<Karyawan> hasilPencarian = new ArrayList<>();

        // Pengembalian semua data jika kolom pencarian kosong
        if (keyword == null || keyword.isBlank()) {
            return new ArrayList<>(daftarKaryawan);
        }
        String lower = keyword.toLowerCase();
        for (Karyawan k : daftarKaryawan) {
            if (k.getNama().toLowerCase().contains(lower) ||
                    k.getId().toLowerCase().contains(lower)) {
                hasilPencarian.add(k);
            }
        }
        return hasilPencarian;
    }
}
