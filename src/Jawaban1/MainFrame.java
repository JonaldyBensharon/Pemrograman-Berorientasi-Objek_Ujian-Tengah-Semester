package Jawaban1;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class MainFrame extends JFrame {
    private Perusahaan perusahaan = new Perusahaan();
    // Pembentukan model tabel yang menyimpan data
    private DefaultTableModel tableModel;

    // Komponen tabel
    private JTable table;

    // Label untuk menampilkan total pengeluaran untuk gaji karyawan
    private JLabel labelTotal;

    // Kolom pencarian
    private JTextField fieldSearch;

    public MainFrame() {
        setTitle("Sistem Manajemen Data Karyawan");

        // Ukuran jendela awal dari program, yaitu lebar 400 px dan tinggi 300 px
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Membuat posisi awal berada di tengah layar
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel atas, yang berisikan tombol
        JPanel containerAtas = new JPanel();
        containerAtas.setLayout(new BoxLayout(containerAtas, BoxLayout.Y_AXIS));
        containerAtas.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel tombol
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));

        // Pengaturan ukuran dan font huruf pada tombol
        Font fontTombol = new Font("Arial", Font.BOLD, 13);

        // Pembuatan tombol "Tambah Karyawan"
        JButton tombolTambah = new JButton("Tambah Karyawan");

        // Pembuatan tombol "Hapus Karyawan"
        JButton tombolHapus = new JButton("Hapus Karyawan");

        // Pembuatan tombol "Ubah Posisi Karyawan"
        JButton tombolUbahPosisi = new JButton("Ubah Posisi Karyawan");

        // Pembuatan tombol "Ubah Gaji Karyawan Karyawan"
        JButton tombolUbahGaji = new JButton("Ubah Gaji Karyawan");

        for (JButton btn : new JButton[]{tombolTambah, tombolHapus, tombolUbahPosisi, tombolUbahGaji}) {
            btn.setFont(fontTombol);
            btn.setFocusPainted(false);
            panelTombol.add(btn);
        }

        containerAtas.add(panelTombol);
        containerAtas.add(Box.createVerticalStrut(10));

        // Pembuatan Kolom pencarian
        JPanel panelSearch = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 7));
        fieldSearch = new JTextField(35);
        // Pengaturan ukuran dan font huruf pada kolom pencarian
        fieldSearch.setFont(new Font("Arial", Font.PLAIN, 14));

        // Placeholder pada kolom pencarian ketika belum ada input yang diterima
        fieldSearch.setText("Cari karyawan");
        fieldSearch.setForeground(Color.GRAY);

        fieldSearch.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (fieldSearch.getText().equals("Cari karyawan")) {
                    fieldSearch.setText("");
                    fieldSearch.setForeground(Color.BLACK);
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (fieldSearch.getText().isEmpty()) {
                    fieldSearch.setText("Cari karyawan");
                    fieldSearch.setForeground(Color.GRAY);
                }
            }
        });

        // Pembuatan tombol Reset untuk membersihkan kolom pencarian dan menampilkan kembali semua data karyawan yang terdaftar
        JButton tombolReset = new JButton("Reset");
        tombolReset.setFont(new Font("Arial", Font.BOLD, 12));

        panelSearch.add(fieldSearch);
        panelSearch.add(tombolReset);

        containerAtas.add(panelSearch);
        add(containerAtas, BorderLayout.NORTH);

        // Wilayah tabel yang berisikan data karyawan
        // Nama atau judul kolom
        String[] kolom = {"ID", "Nama", "Posisi", "Divisi", "Gaji"};

        // Model awal tabel yang diisi dengan data kosong
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            // data karyawan tidak dapat langsung diedit pada tabel untuk menjaga konsistensi tampilan
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Pembuatan tabel
        table = new JTable(tableModel);

        // Menghilangkan seleksi jika pengguna menekan area kosong pada program
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                // Pembersihan seleksi jika klik di luar tabel
                if (row == -1) {
                    table.clearSelection();
                }
            }
        });

        // Mencegah pemindahan urutan kolom oleh pengguna
        table.getTableHeader().setReorderingAllowed(false);

        // Membatasi hanya ada 1 seleksi baris data
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Membersihkan seleksi saat klik di luar tabel
        getContentPane().addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                if (!SwingUtilities.isDescendingFrom(e.getComponent(), table)) {
                    table.clearSelection();
                }
            }
        });

        // Pengaturan ukuran dan font huruf pada setiap data
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(25);

        // Pengaturan ukuran dan font huruf pada judul kolom
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));

        // Pendefinisian susunan rata tengah pada tabel
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);

        // Pendefinisian susunan rata kanan pada tabel
        DefaultTableCellRenderer right = new DefaultTableCellRenderer();
        right.setHorizontalAlignment(JLabel.RIGHT);

        // Kolom indeks ke-0 (ID) sampai kolom indeks ke-3 (Divisi) memiliki susunan teks rata tengah
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        // Kolom indeks ke-4 (Gaji) memiliki susunan teks rata kanan
        table.getColumnModel().getColumn(4).setCellRenderer(right);

        // Pembungkusan tabel untuk memungkinkan pergeseran/scroll
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        // Panel bawah berisikan label total pengeluaran untuk gaji karyawan
        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Pengaturan label teks di panel bawah
        labelTotal = new JLabel("Total Pengeluaran untuk Gaji: Rp 0");
        labelTotal.setFont(new Font("Arial", Font.BOLD, 16));
        panelBawah.add(labelTotal, BorderLayout.EAST);
        add(panelBawah, BorderLayout.SOUTH);

        // Tindakan program bila tombol "Tambah Karyawan" ditekan
        tombolTambah.addActionListener(e -> {
            try {
                String nama = ValidasiInput.inputString("Masukkan nama:");
                String posisi = ValidasiInput.inputString("Masukkan posisi:");
                String divisi = ValidasiInput.inputString("Masukkan divisi:");
                double gaji = ValidasiInput.inputDouble("Masukkan gaji:");

                perusahaan.tambahKaryawan(nama, posisi, divisi, gaji);
                // Refresh tampilan tabel setelah data karyawan baru ditambahkan
                refreshTable(perusahaan.getSemuaKaryawan());
            } catch (RuntimeException ex) {
                // Menangani input cancel
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // Tindakan program bila tombol "Hapus Karyawan" ditekan
        tombolHapus.addActionListener(e -> {
            // Pengambilan index baris yang diseleksi
            int selectedRow = table.getSelectedRow();

            // Validasi bila pengguna belum memilih baris
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Pilih baris data karyawan yang ingin dihapus terlebih dahulu.");
                return;
            }

            // Pengambilan ID Karyawan dari kolom pertama pada tabel
            String id = table.getValueAt(selectedRow, 0).toString();

            // Konfirmasi akhir untuk memastikan pengguna memang ingin menghapus data karyawan
            int konfirmasi = JOptionPane.showConfirmDialog(
                    this,
                    "Apakah Anda yakin ingin menghapus karyawan dengan ID " + id + "?",
                    "Konfirmasi Penghapusan",
                    JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {
                try {
                    // Penggunaan metode hapusKaryawan untuk menghapus karyawan dengan ID yang dipilih
                    perusahaan.hapusKaryawan(id);

                    // Pembaruan tampilan tabel setelah perubahan data
                    refreshTable(perusahaan.getSemuaKaryawan());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            }
        });

        // Tindakan program bila tombol "Ubah Posisi Karyawan" ditekan
        tombolUbahPosisi.addActionListener(e -> {
            // Pengambilan index baris yang diseleksi
            int selectedRow = table.getSelectedRow();

            // Validasi bila pengguna belum memilih baris
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Pilih baris data karyawan yang ingin diubah terlebih dahulu.");
                return;
            }

            // Pengambilan ID Karyawan dari kolom pertama pada tabel
            String id = table.getValueAt(selectedRow, 0).toString();

            try {
                // Pengambilan input posisi baru
                String posisiBaru = ValidasiInput.inputString("Masukkan posisi baru:");

                // Penggunaan metode ubahPosisi untuk memperbarui posisi karyawan
                perusahaan.ubahPosisi(id, posisiBaru);
                refreshTable(perusahaan.getSemuaKaryawan());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // Tindakan program bila tombol "Ubah Gaji Karyawan" ditekan
        tombolUbahGaji.addActionListener(e -> {
            // Pengambilan index baris yang diseleksi
            int selectedRow = table.getSelectedRow();

            // Validasi bila pengguna belum memilih baris
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Pilih baris data karyawan yang ingin diubah terlebih dahulu.");
                return;
            }

            // Pengambilan ID Karyawan dari kolom pertama pada tabel
            String id = table.getValueAt(selectedRow, 0).toString();

            try {
                // Pengambilan input gaji baru
                double gajiBaru = ValidasiInput.inputDouble("Masukkan gaji baru:");

                // Penggunaan metode ubahGaji untuk memperbarui gaji karyawan
                perusahaan.ubahGaji(id, gajiBaru);
                refreshTable(perusahaan.getSemuaKaryawan());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // Tindakan program bila tombol "Reset"ditekan
        tombolReset.addActionListener(e -> {
            fieldSearch.setText("");
            // Tabel kembali menampilkan semua data karyawan yang terdaftar
            refreshTable(perusahaan.getSemuaKaryawan());
        });

        // Pencarian dilakukan dengan penyesuaian input ke kolom pencarian
        fieldSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                lakukanPencarian();
            }
        });
    }

    // Metode lakukanPencarian untuk mencari karyawan
    private void lakukanPencarian() {
        String keyword = fieldSearch.getText();
        List<Karyawan> hasilPencarian = perusahaan.cariKaryawan(keyword);

        // Memperbarui tabel agar cukup menampilkan data karyawan yang dicari
        refreshTable(hasilPencarian);
    }

    // Metode refreshTable untuk memperbarui/mensinkronisasi tampilan tabel setelah adanya perubahan
    private void refreshTable(List<Karyawan> data) {
        // Hapus semua data lama di tabel
        tableModel.setRowCount(0);

        double total = 0;
        // Ambil data terbaru
        for (Karyawan k : data) {
            tableModel.addRow(new Object[]{
                    k.getId(),
                    k.getNama(),
                    k.getPosisi(),
                    k.getDivisi(),
                    formatRupiah(k.getGaji())
            });
            // Perhitungan total pengeluaran untuk gaji
            total += k.getGaji();
        }
        labelTotal.setText("Total Pengeluaran untuk Gaji: " + formatRupiah(total));
    }

    // Membuat format angka mengikut nilai mata uang Rupiah, yaitu setiap 3 digit angka dipisahkan oleh tanda titik
    private String formatRupiah(double nilai) {
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        formatRupiah.setMaximumFractionDigits(0);
        return formatRupiah.format(nilai);
    }
}
