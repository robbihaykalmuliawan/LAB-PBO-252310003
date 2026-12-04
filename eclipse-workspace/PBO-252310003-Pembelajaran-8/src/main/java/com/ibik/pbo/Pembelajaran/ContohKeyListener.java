package com.ibik.pbo.Pembelajaran;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class ContohKeyListener extends JFrame {

    private static final long serialVersionUID = 1L;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ContohKeyListener().setVisible(true);
            }
        });
    }

    public ContohKeyListener() {
        setTitle("Contoh Key Listener");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 400);
        setLocationRelativeTo(null);

        PanelGambar panel = new PanelGambar();
        setContentPane(panel);
        panel.requestFocusInWindow();
    }

    // Panel yang menggambar objek dan menangani KeyListener
    private static class PanelGambar extends JPanel implements KeyListener {

        private static final long serialVersionUID = 1L;

        private static final int LEBAR = 90;
        private static final int TINGGI = 50;
        private static final int LANGKAH = 10;

        private int x = 250;
        private int y = 150;
        private int tampilan = 0; // 0 = sirip merah di kiri, 1 = sirip di kanan

        public PanelGambar() {
            setBackground(Color.BLUE);
            setFocusable(true);
            addKeyListener(this);
        }

        public void keyPressed(KeyEvent e) {
            int k = e.getKeyCode();

            if (k == KeyEvent.VK_A || k == KeyEvent.VK_LEFT) {
                x -= LANGKAH;
            } else if (k == KeyEvent.VK_D || k == KeyEvent.VK_RIGHT) {
                x += LANGKAH;
            } else if (k == KeyEvent.VK_W || k == KeyEvent.VK_UP) {
                y -= LANGKAH;
            } else if (k == KeyEvent.VK_S || k == KeyEvent.VK_DOWN) {
                y += LANGKAH;
            } else {
                return;
            }

            // Jika menyentuh ujung layar, objek berganti dan posisi dijaga di dalam frame
            boolean kenaUjung = false;
            if (x <= 0) {
                x = 0;
                kenaUjung = true;
            }
            if (x >= getWidth() - LEBAR) {
                x = getWidth() - LEBAR;
                kenaUjung = true;
            }
            if (y <= 0) {
                y = 0;
                kenaUjung = true;
            }
            if (y >= getHeight() - TINGGI) {
                y = getHeight() - TINGGI;
                kenaUjung = true;
            }
            if (kenaUjung) {
                tampilan = (tampilan == 0) ? 1 : 0;
            }
            repaint();
        }

        public void keyReleased(KeyEvent e) {
        }

        public void keyTyped(KeyEvent e) {
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Sirip merah (kiri atau kanan tergantung tampilan)
            g2.setColor(Color.RED);
            if (tampilan == 0) {
                g2.fillPolygon(new int[] { x, x + 25, x + 25 }, new int[] { y + 25, y + 5, y + 45 }, 3);
            } else {
                g2.fillPolygon(new int[] { x + LEBAR, x + LEBAR - 25, x + LEBAR - 25 },
                        new int[] { y + 25, y + 5, y + 45 }, 3);
            }

            // Badan
            g2.setColor(Color.DARK_GRAY);
            g2.fillRoundRect(x + 15, y + 3, LEBAR - 30, TINGGI - 6, 40, 40);
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(x + 20, y + 8, LEBAR - 40, TINGGI - 16, 35, 35);

            // Mata
            g2.setColor(Color.BLACK);
            g2.fillOval(x + LEBAR / 2 - 10, y + TINGGI / 2 - 10, 20, 20);
            g2.setColor(Color.WHITE);
            int geser = (tampilan == 0) ? 3 : -3;
            g2.fillOval(x + LEBAR / 2 - 3 + geser, y + TINGGI / 2 - 5, 7, 7);
        }
    }
}