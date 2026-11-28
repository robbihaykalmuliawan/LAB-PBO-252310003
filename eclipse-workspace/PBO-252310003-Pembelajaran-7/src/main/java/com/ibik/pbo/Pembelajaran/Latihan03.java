package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;

public class Latihan03 extends JFrame {

    private static final String NAMA = "Febry D F";
    private static final String EMAIL = "febrid@ibik.ac.id";
    private static final String NPM = "252310003";

    private JTextField txtEmail = new JTextField(20);
    private JPasswordField txtPassword = new JPasswordField(20);
    private JCheckBox chkRemember = new JCheckBox("Remember Password");

    public Latihan03() {
        setTitle("Latihan 03 - Login");
        setSize(380, 240);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 12));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        form.add(new JLabel("Email"));    form.add(txtEmail);
        form.add(new JLabel("Password")); form.add(txtPassword);
        form.add(new JLabel(""));         form.add(chkRemember);

        JButton btnLogin = new JButton("Login");
        btnLogin.addActionListener(e -> login());
        JPanel pnlBtn = new JPanel();
        pnlBtn.add(btnLogin);

        setLayout(new BorderLayout());
        add(form, BorderLayout.CENTER);
        add(pnlBtn, BorderLayout.SOUTH);
    }

    private void login() {
        String email = txtEmail.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        if (email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Silahkan mengisi data dengan benar",
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
        } else if (!email.equalsIgnoreCase(EMAIL) || !pass.equals(NPM)) {
            JOptionPane.showMessageDialog(this, "Data yang anda masukan salah",
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Selamat Datang " + NAMA,
                    "Login Berhasil", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Latihan03().setVisible(true));
    }
}