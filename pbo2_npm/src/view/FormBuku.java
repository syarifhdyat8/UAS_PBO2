package view;

import dao.BukuDAO;
import model.Buku;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormBuku extends JFrame {

    private final JTextField txtId = new JTextField(12);
    private final JTextField txtJudul = new JTextField(22);
    private final JTextField txtPengarang = new JTextField(18);

    private final JComboBox<String> cbPenerbit = new JComboBox<>(new String[]{
            "Informatika", "Erlangga", "Gramedia", "Andi", "Mizan", "Lainnya"
    });

    private final JTextField txtTahun = new JTextField(8);
    private final JSpinner spStok = new JSpinner(new SpinnerNumberModel(0, 0, 999999, 1));
    private final JTextField txtHarga = new JTextField(12);

    private final JButton btnSimpan = new JButton("Simpan");
    private final JButton btnUbah = new JButton("Ubah");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnReset = new JButton("Reset");

    private final JTable tblBuku = new JTable();
    private DefaultTableModel tableModel;

    private final BukuDAO dao = new BukuDAO();

    public FormBuku() {
        setTitle("UAS PBO 2 - CRUD Buku");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 520);
        setLocationRelativeTo(null);

        cbPenerbit.setEditable(true);

        initTable();
        initLayout();
        initEvent();

        loadData();
        resetForm();
    }

    private void initTable() {
        tableModel = new DefaultTableModel(new Object[]{
                "ID Buku", "Judul", "Pengarang", "Penerbit", "Tahun", "Stok", "Harga"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblBuku.setModel(tableModel);
        tblBuku.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void initLayout() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        int r = 0;

        g.gridx = 0; g.gridy = r; formPanel.add(new JLabel("ID Buku"), g);
        g.gridx = 1; g.gridy = r; formPanel.add(txtId, g);

        r++;
        g.gridx = 0; g.gridy = r; formPanel.add(new JLabel("Judul Buku"), g);
        g.gridx = 1; g.gridy = r; formPanel.add(txtJudul, g);

        r++;
        g.gridx = 0; g.gridy = r; formPanel.add(new JLabel("Pengarang"), g);
        g.gridx = 1; g.gridy = r; formPanel.add(txtPengarang, g);

        r++;
        g.gridx = 0; g.gridy = r; formPanel.add(new JLabel("Penerbit"), g);
        g.gridx = 1; g.gridy = r; formPanel.add(cbPenerbit, g);

        r++;
        g.gridx = 0; g.gridy = r; formPanel.add(new JLabel("Tahun Terbit"), g);
        g.gridx = 1; g.gridy = r; formPanel.add(txtTahun, g);

        r++;
        g.gridx = 0; g.gridy = r; formPanel.add(new JLabel("Stok"), g);
        g.gridx = 1; g.gridy = r; formPanel.add(spStok, g);

        r++;
        g.gridx = 0; g.gridy = r; formPanel.add(new JLabel("Harga"), g);
        g.gridx = 1; g.gridy = r; formPanel.add(txtHarga, g);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnPanel.add(btnSimpan);
        btnPanel.add(btnUbah);
        btnPanel.add(btnHapus);
        btnPanel.add(btnReset);

        JPanel left = new JPanel(new BorderLayout(0, 10));
        left.setBorder(BorderFactory.createTitledBorder("Form Input"));
        left.add(formPanel, BorderLayout.CENTER);
        left.add(btnPanel, BorderLayout.SOUTH);

        JScrollPane scroll = new JScrollPane(tblBuku);
        scroll.setBorder(BorderFactory.createTitledBorder("Data Buku"));

        setLayout(new BorderLayout(10, 10));
        add(left, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
    }

    private void initEvent() {

    btnSimpan.addActionListener(e -> {
        try {
            Buku b = ambilDariForm();
            if (dao.simpan(b)) {
                JOptionPane.showMessageDialog(this, "Data berhasil disimpan");
                loadData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal simpan (ID mungkin sudah ada)");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnUbah.addActionListener(e -> {
        try {
            Buku b = ambilDariForm();
            if (dao.ubah(b)) {
                JOptionPane.showMessageDialog(this, "Data berhasil diubah");
                loadData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal ubah data");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    btnHapus.addActionListener(e -> {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data dulu dari tabel");
            return;
        }

        int ok = JOptionPane.showConfirmDialog(
                this,
                "Hapus data ID " + id + " ?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (ok == JOptionPane.YES_OPTION) {
            if (dao.hapus(id)) {
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus");
                loadData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal hapus data");
            }
        }
    });

    btnReset.addActionListener(e -> resetForm());

    // Event klik tabel -> isi form
    tblBuku.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int row = tblBuku.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtJudul.setText(tableModel.getValueAt(row, 1).toString());
                txtPengarang.setText(tableModel.getValueAt(row, 2).toString());
                cbPenerbit.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                txtTahun.setText(tableModel.getValueAt(row, 4).toString());
                spStok.setValue(Integer.parseInt(tableModel.getValueAt(row, 5).toString()));
                txtHarga.setText(tableModel.getValueAt(row, 6).toString());

                txtId.setEditable(false);
            }
        }
    });
}



    private Buku ambilDariForm() {
        String id = txtId.getText().trim();
        String judul = txtJudul.getText().trim();
        String pengarang = txtPengarang.getText().trim();
        String penerbit = String.valueOf(cbPenerbit.getSelectedItem()).trim();
        String tahunStr = txtTahun.getText().trim();
        String hargaStr = txtHarga.getText().trim();
        int stok = (Integer) spStok.getValue();

        if (id.isEmpty()) throw new IllegalArgumentException("ID Buku wajib diisi (contoh B001)");
        if (judul.isEmpty()) throw new IllegalArgumentException("Judul Buku wajib diisi");
        if (pengarang.isEmpty()) throw new IllegalArgumentException("Pengarang wajib diisi");
        if (penerbit.isEmpty()) throw new IllegalArgumentException("Penerbit wajib diisi");
        if (tahunStr.isEmpty()) throw new IllegalArgumentException("Tahun Terbit wajib diisi");
        if (hargaStr.isEmpty()) throw new IllegalArgumentException("Harga wajib diisi");

        int tahun;
        int harga;

        try { tahun = Integer.parseInt(tahunStr); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Tahun Terbit harus angka"); }

        try { harga = Integer.parseInt(hargaStr); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Harga harus angka"); }

        return new Buku(id, judul, pengarang, penerbit, tahun, stok, harga);
    }

    private void resetForm() {
        txtId.setText("");
        txtJudul.setText("");
        txtPengarang.setText("");
        cbPenerbit.setSelectedIndex(0);
        txtTahun.setText("");
        spStok.setValue(0);
        txtHarga.setText("");
        txtId.setEditable(true);
        tblBuku.clearSelection();
        txtId.requestFocus();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Buku> list = dao.tampil();
        for (Buku b : list) {
            tableModel.addRow(new Object[]{
                    b.getIdBuku(),
                    b.getJudulBuku(),
                    b.getPengarang(),
                    b.getPenerbit(),
                    b.getTahunTerbit(),
                    b.getStok(),
                    b.getHarga()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormBuku().setVisible(true));
    }
}
    