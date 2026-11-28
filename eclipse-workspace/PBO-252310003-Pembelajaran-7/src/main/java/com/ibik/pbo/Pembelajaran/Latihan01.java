package com.ibik.pbo.Pembelajaran;

import javax.swing.*;
import java.awt.*;

public class Latihan01 extends JFrame {

    public Latihan01() {
        setTitle("Latihan 01");
        setSize(400, 150);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));

        String halo = "\u30CF\u30ED\u30FC";
        String minna = "\u307F\u3093\u306A";

        JButton btnHalo = new JButton(halo);
        JButton btnMinna = new JButton(minna);
        JButton btnIbik = new JButton("IBIK");

        btnHalo.addActionListener(e -> tampil("You just click " + halo,
                halo + " is a word for 'Hello'"));
        btnMinna.addActionListener(e -> tampil("You just click " + minna,
                minna + " is a word for 'Everyone'"));
        btnIbik.addActionListener(e -> tampil("You just click IBIK",
                "IBIK is an acronym for 'Institut Bisnis dan Informatika Kesatuan'"));

        add(btnHalo);
        add(btnMinna);
        add(btnIbik);
    }

    private void tampil(String judul, String pesan) {
        JOptionPane.showMessageDialog(this, pesan, judul, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Latihan01().setVisible(true));
    }
}