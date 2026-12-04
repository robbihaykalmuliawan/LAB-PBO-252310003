package com.ibik.pbo.Pembelajaran;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class FormPenilaian extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtNpm;
    private JTextField txtNama;
    private JRadioButton[] rbNilai;
    private ButtonGroup groupNilai;
    private JTable table;
    private DefaultTableModel model;

    public FormPenilaian() {
        setTitle("Latihan 05");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 520);
        setLocationRelativeTo(null);

        // ===== Menu =====
        JMenuBar menuBar = new JMenuBar();
        JMenu mnFile = new JMenu("File");
        JMenuItem miNew = new JMenuItem("New");
        JMenuItem miSave = new JMenuItem("Save");
        JMenuItem miExit = new JMenuItem("Exit");
        mnFile.add(miNew);
        mnFile.add(miSave);
        mnFile.add(miExit);
        menuBar.add(mnFile);
        menuBar.add(new JMenu("Edit"));
        menuBar.add(new JMenu("Help"));
        setJMenuBar(menuBar);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblJudul = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblJudul.setBounds(0, 10, 884, 30);
        contentPane.add(lblJudul);

        // ===== Form kiri =====
        JLabel lblNpm = new JLabel("NPM");
        lblNpm.setBounds(20, 60, 100, 25);
        contentPane.add(lblNpm);

        txtNpm = new JTextField();
        txtNpm.setBounds(20, 88, 290, 30);
        contentPane.add(txtNpm);

        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(20, 130, 100, 25);
        contentPane.add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(20, 158, 290, 30);
        contentPane.add(txtNama);

        JLabel lblNilai = new JLabel("Nilai");
        lblNilai.setBounds(20, 200, 100, 25);
        contentPane.add(lblNilai);

        String[] grade = { "A", "B", "C", "D", "E", "F" };
        rbNilai = new JRadioButton[grade.length];
        groupNilai = new ButtonGroup();
        for (int i = 0; i < grade.length; i++) {
            rbNilai[i] = new JRadioButton(grade[i]);
            rbNilai[i].setBounds(20 + i * 50, 230, 50, 25);
            groupNilai.add(rbNilai[i]);
            contentPane.add(rbNilai[i]);
        }

        JButton btnSave = new JButton("Save");
        btnSave.setBounds(20, 280, 90, 35);
        contentPane.add(btnSave);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(120, 280, 90, 35);
        contentPane.add(btnDelete);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(220, 280, 90, 35);
        contentPane.add(btnClear);

        // ===== Tabel kanan =====
        model = new DefaultTableModel(new Object[] { "NPM", "Nama", "Nilai" }, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        model.addRow(new Object[] { "212310018", "FATHURAHMAN AL FARIDZI", "B" });
        model.addRow(new Object[] { "212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C" });
        model.addRow(new Object[] { "212310020", "MUHAMAD SUBHAN RIZKI AFIA", "A" });

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(330, 60, 535, 400);
        contentPane.add(scroll);

        // ===== Event =====
        ActionListener aksiSave = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                simpan();
            }
        };
        btnSave.addActionListener(aksiSave);
        miSave.addActionListener(aksiSave);

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                hapus();
            }
        });

        ActionListener aksiClear = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bersihkan();
            }
        };
        btnClear.addActionListener(aksiClear);
        miNew.addActionListener(aksiClear);

        miExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Klik baris tabel -> isi form
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                int row = table.getSelectedRow();
                if (!e.getValueIsAdjusting() && row >= 0) {
                    txtNpm.setText(model.getValueAt(row, 0).toString());
                    txtNama.setText(model.getValueAt(row, 1).toString());
                    String nilai = model.getValueAt(row, 2).toString();
                    for (int i = 0; i < rbNilai.length; i++) {
                        if (rbNilai[i].getText().equals(nilai)) {
                            rbNilai[i].setSelected(true);
                        }
                    }
                }
            }
        });
    }

    private String nilaiTerpilih() {
        for (int i = 0; i < rbNilai.length; i++) {
            if (rbNilai[i].isSelected()) {
                return rbNilai[i].getText();
            }
        }
        return null;
    }

    private void simpan() {
        String npm = txtNpm.getText().trim();
        String nama = txtNama.getText().trim();
        String nilai = nilaiTerpilih();

        if (npm.isEmpty() || nama.isEmpty() || nilai == null) {
            JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai harus diisi",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Jika NPM sudah ada, update; jika belum, tambah baris baru
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equals(npm)) {
                model.setValueAt(nama, i, 1);
                model.setValueAt(nilai, i, 2);
                bersihkan();
                return;
            }
        }
        model.addRow(new Object[] { npm, nama, nilai });
        bersihkan();
    }

    private void hapus() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel terlebih dahulu",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this, "Hapus data ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            bersihkan();
        }
    }

    private void bersihkan() {
        txtNpm.setText("");
        txtNama.setText("");
        groupNilai.clearSelection();
        table.clearSelection();
        txtNpm.requestFocus();
    }
}