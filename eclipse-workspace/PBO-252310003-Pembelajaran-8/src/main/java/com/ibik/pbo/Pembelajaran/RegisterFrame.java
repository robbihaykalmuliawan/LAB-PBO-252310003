package com.ibik.pbo.Pembelajaran;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class RegisterFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtFullname;
    private JTextField txtEmail;
    private JTextField txtPhone;
    private JRadioButton rbFemale;
    private JRadioButton rbMale;
    private JComboBox<String> cbCitizenship;

    public RegisterFrame(final LoginFrame parent) {
        setTitle("Register");
        // Saat frame ditutup (termasuk setelah Submit), kembali ke Login
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                parent.setVisible(true);
            }
        });
        setBounds(100, 100, 420, 340);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        addLabel(contentPane, "Fullname", 30, 30);
        txtFullname = new JTextField();
        txtFullname.setBounds(140, 30, 230, 25);
        contentPane.add(txtFullname);

        addLabel(contentPane, "Email", 30, 70);
        txtEmail = new JTextField();
        txtEmail.setBounds(140, 70, 230, 25);
        contentPane.add(txtEmail);

        addLabel(contentPane, "Phone", 30, 110);
        txtPhone = new JTextField();
        txtPhone.setBounds(140, 110, 230, 25);
        contentPane.add(txtPhone);

        addLabel(contentPane, "Gender", 30, 150);
        rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(140, 150, 90, 25);
        rbMale = new JRadioButton("Male");
        rbMale.setBounds(240, 150, 90, 25);
        rbFemale.setSelected(true);
        ButtonGroup group = new ButtonGroup();
        group.add(rbFemale);
        group.add(rbMale);
        contentPane.add(rbFemale);
        contentPane.add(rbMale);

        addLabel(contentPane, "Citizenship", 30, 190);
        cbCitizenship = new JComboBox<String>(new String[] { "Indonesia", "Malaysia", "Singapore", "Other" });
        cbCitizenship.setBounds(140, 190, 230, 25);
        contentPane.add(cbCitizenship);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(140, 235, 120, 30);
        contentPane.add(btnSubmit);

        JLabel lblCopy = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);
        lblCopy.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblCopy.setBounds(100, 275, 220, 20);
        contentPane.add(lblCopy);

        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nama = txtFullname.getText().trim();
                String email = txtEmail.getText().trim();
                String phone = txtPhone.getText().trim();

                if (nama.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                    JOptionPane.showMessageDialog(RegisterFrame.this,
                            "Semua field harus diisi",
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String gender = rbFemale.isSelected() ? "Female" : "Male";
                String pesan = "Data anda adalah:\n"
                        + "Fullname: " + nama + "\n"
                        + "Email: " + email + "\n"
                        + "Phone: " + phone + "\n"
                        + "Gender: " + gender + "\n"
                        + "Citizenship: " + cbCitizenship.getSelectedItem();

                JOptionPane.showMessageDialog(RegisterFrame.this, pesan,
                        "Berhasil ditambahkan", JOptionPane.INFORMATION_MESSAGE);
                dispose(); // otomatis kembali ke Login lewat windowClosed
            }
        });
    }

    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 100, 25);
        panel.add(label);
    }
}