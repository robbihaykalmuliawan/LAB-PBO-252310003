package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Latihan04 extends JFrame {

    private JTextField txtNpm = new JTextField();
    private JTextField txtNama = new JTextField();
    private JRadioButton[] rbNilai = new JRadioButton[6];
    private ButtonGroup bgNilai = new ButtonGroup();
    private DefaultTableModel model = new DefaultTableModel(new String[] { "NPM", "Nama", "Nilai" }, 0);
    private JTable table = new JTable(model);

    public Latihan04() {
        setTitle("Latihan 04");
        setSize(850, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        setJMenuBar(buatMenu());

        JLabel judul = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        judul.setFont(judul.getFont().deriveFont(Font.BOLD, 16f));
        add(judul, BorderLayout.NORTH);

        JPanel kiri = new JPanel(new GridLayout(0, 1, 5, 5));
        kiri.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        kiri.add(new JLabel("NPM"));
        kiri.add(txtNpm);
        kiri.add(new JLabel("Nama"));
        kiri.add(txtNama);
        kiri.add(new JLabel("Nilai"));

        JPanel pnlNilai = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String[] huruf = { "A", "B", "C", "D", "E", "F" };
        for (int i = 0; i < huruf.length; i++) {
            rbNilai[i] = new JRadioButton(huruf[i]);
            bgNilai.add(rbNilai[i]);
            pnlNilai.add(rbNilai[i]);
        }
        kiri.add(pnlNilai);

        JButton btnSave = new JButton("Save");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");
        JPanel pnlBtn = new JPanel(new GridLayout(1, 3, 5, 5));
        pnlBtn.add(btnSave);
        pnlBtn.add(btnDelete);
        pnlBtn.add(btnClear);
        kiri.add(pnlBtn);

        btnSave.addActionListener(e -> simpan());
        btnDelete.addActionListener(e -> hapus());
        btnClear.addActionListener(e -> bersihkan());

        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (!e.getValueIsAdjusting() && r >= 0) {
                txtNpm.setText(model.getValueAt(r, 0).toString());
                txtNama.setText(model.getValueAt(r, 1).toString());
                String n = model.getValueAt(r, 2).toString();
                for (JRadioButton rb : rbNilai) {
                    if (rb.getText().equals(n)) rb.setSelected(true);
                }
            }
        });

        model.addRow(new Object[] { "212310018", "FATHURAHMAN AL FARIDZI", "B" });
        model.addRow(new Object[] { "212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C" });
        model.addRow(new Object[] { "212310020", "MUHAMAD SUBHAN RIZKI AFIA", "A" });

        add(kiri, BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);
        kiri.setPreferredSize(new Dimension(320, 0));
    }

    private JMenuBar buatMenu() {
        JMenuBar bar = new JMenuBar();

        JMenu file = new JMenu("File");
        JMenuItem miNew = new JMenuItem("New");
        JMenuItem miSave = new JMenuItem("Save");
        JMenuItem miExit = new JMenuItem("Exit");
        miNew.addActionListener(e -> bersihkan());
        miSave.addActionListener(e -> simpan());
        miExit.addActionListener(e -> System.exit(0));
        file.add(miNew);
        file.add(miSave);
        file.addSeparator();
        file.add(miExit);

        JMenu edit = new JMenu("Edit");
        JMenuItem miHapus = new JMenuItem("Delete");
        JMenuItem miClear = new JMenuItem("Clear");
        miHapus.addActionListener(e -> hapus());
        miClear.addActionListener(e -> bersihkan());
        edit.add(miHapus);
        edit.add(miClear);

        JMenu help = new JMenu("Help");
        JMenuItem miAbout = new JMenuItem("About");
        miAbout.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Form Penilaian Matakuliah PBO\nIBIK", "About", JOptionPane.INFORMATION_MESSAGE));
        help.add(miAbout);

        bar.add(file);
        bar.add(edit);
        bar.add(help);
        return bar;
    }

    private String nilaiTerpilih() {
        for (JRadioButton rb : rbNilai) {
            if (rb.isSelected()) return rb.getText();
        }
        return "";
    }

    private void simpan() {
        String npm = txtNpm.getText().trim();
        String nama = txtNama.getText().trim();
        String nilai = nilaiTerpilih();
        if (npm.isEmpty() || nama.isEmpty() || nilai.isEmpty()) {
            JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai harus diisi!",
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
            return;
        }
        model.addRow(new Object[] { npm, nama, nilai });
        bersihkan();
    }

    private void hapus() {
        int r = table.getSelectedRow();
        if (r < 0) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang akan dihapus.",
                    "Info", JOptionPane.WARNING_MESSAGE);
            return;
        }
        model.removeRow(r);
        bersihkan();
    }

    private void bersihkan() {
        txtNpm.setText("");
        txtNama.setText("");
        bgNilai.clearSelection();
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Latihan04().setVisible(true));
    }
}