package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;

public class Latihan02 extends JFrame {

    private JTextField txtNama = new JTextField(20);
    private JTextField txtEmail = new JTextField(20);
    private JTextField txtPhone = new JTextField(20);
    private JRadioButton rbFemale = new JRadioButton("Female");
    private JRadioButton rbMale = new JRadioButton("Male");
    private JComboBox<String> cbCitizen = new JComboBox<>(
            new String[] { "", "Indonesia", "Malaysia", "Singapura", "Lainnya" });

    public Latihan02() {
        setTitle("Latihan 02");
        setSize(420, 330);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbFemale);
        bg.add(rbMale);
        JPanel pnlGender = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        pnlGender.add(rbFemale);
        pnlGender.add(rbMale);

        JPanel form = new JPanel(new GridLayout(5, 2, 8, 12));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        form.add(new JLabel("Fullname"));    form.add(txtNama);
        form.add(new JLabel("Email"));       form.add(txtEmail);
        form.add(new JLabel("Phone"));       form.add(txtPhone);
        form.add(new JLabel("Gender"));      form.add(pnlGender);
        form.add(new JLabel("Citizenship")); form.add(cbCitizen);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(e -> submit());
        JPanel pnlBtn = new JPanel();
        pnlBtn.add(btnSubmit);

        JLabel lblCopy = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);

        JPanel bawah = new JPanel(new BorderLayout());
        bawah.add(pnlBtn, BorderLayout.CENTER);
        bawah.add(lblCopy, BorderLayout.SOUTH);

        add(form, BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
    }

    private void submit() {
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String gender = rbFemale.isSelected() ? "Female" : (rbMale.isSelected() ? "Male" : "");
        String citizen = (String) cbCitizen.getSelectedItem();

        if (nama.isEmpty() || email.isEmpty() || phone.isEmpty()
                || gender.isEmpty() || citizen == null || citizen.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Data tidak boleh kosong. Silakan periksa kembali isian anda.",
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String info = "Fullname    : " + nama + "\n"
                    + "Email       : " + email + "\n"
                    + "Phone       : " + phone + "\n"
                    + "Gender      : " + gender + "\n"
                    + "Citizenship : " + citizen;
        JOptionPane.showMessageDialog(this, info, "Data Anda", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Latihan02().setVisible(true));
    }
}