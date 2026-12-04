package com.ibik.pbo.Pembelajaran;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    // Akun yang dianggap valid
    private static final String EMAIL_VALID = "asdos.pbo@ibik.ac.id";
    private static final String PASSWORD_VALID = "123456";

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JCheckBox chkRemember;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }

    public LoginFrame() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 420, 270);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(30, 40, 80, 25);
        contentPane.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(130, 40, 240, 25);
        contentPane.add(txtEmail);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(30, 80, 80, 25);
        contentPane.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(130, 80, 240, 25);
        contentPane.add(txtPassword);

        chkRemember = new JCheckBox("Remember password ?");
        chkRemember.setBounds(130, 115, 200, 25);
        contentPane.add(chkRemember);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(130, 155, 100, 30);
        contentPane.add(btnRegister);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(240, 155, 100, 30);
        contentPane.add(btnLogin);

        JLabel lblCopy = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);
        lblCopy.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblCopy.setForeground(Color.DARK_GRAY);
        lblCopy.setBounds(100, 205, 220, 20);
        contentPane.add(lblCopy);

        // Tombol Register -> buka RegisterFrame
        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                RegisterFrame register = new RegisterFrame(LoginFrame.this);
                register.setVisible(true);
                setVisible(false);
            }
        });

        // Tombol Login -> cek data, tampilkan dialog, buka FormPenilaian
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String email = txtEmail.getText().trim();
                String password = new String(txtPassword.getPassword());

                if (email.equals(EMAIL_VALID) && password.equals(PASSWORD_VALID)) {
                    JOptionPane.showMessageDialog(LoginFrame.this,
                            "Selamat datang Asisten Dosen PBO",
                            "Data ditemukan",
                            JOptionPane.INFORMATION_MESSAGE);
                    new FormPenilaian().setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(LoginFrame.this,
                            "Email atau password salah",
                            "Login gagal",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}