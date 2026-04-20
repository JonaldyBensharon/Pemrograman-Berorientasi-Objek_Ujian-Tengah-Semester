package Jawaban1;

import javax.swing.JOptionPane;

// Kelas yang dibutuhkan untuk membantu validasi input pengguna dari GUI
public class ValidasiInput {

    // Meminta input String yang tidak boleh kosong
    public static String inputString(String pesan) {
        while (true) {
            String input = JOptionPane.showInputDialog(pesan);
            // Jika pengguna menekan tombol cancel, proses input akan  dihentikan
            if (input == null) {
                throw new RuntimeException("Input dibatalkan.");
            }

            // Jika pengguna tidak menginputkan karakter apa pun, program meminta ulang input
            if (input.isBlank()) {
                JOptionPane.showMessageDialog(null, "Input tidak boleh kosong.");
                continue;
            }
            return input;
        }
    }

    // Meminta input angka untuk atribut gaji karyawan
    public static double inputDouble(String pesan) {
        while (true) {
            String input = JOptionPane.showInputDialog(pesan);

            if (input == null) {
                throw new RuntimeException("Input dibatalkan.");
            }

            try {
                double value = Double.parseDouble(input);
                // Jika pengguna menginputkan bilangan negatif, program meminta ulang input
                if (value < 0) {
                    JOptionPane.showMessageDialog(null, "Nilai tidak boleh negatif.");
                    continue;
                }
                return value;

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Input tidak valid. Masukkan angka.");
            }
        }
    }
}

