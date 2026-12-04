package Quiz_2;

import java.awt.EventQueue;
import java.awt.Font;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Quiz_2 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private final String[] PILIHAN = {"batu", "gunting", "kertas"};
    private final Random random = new Random();

    private int skorPlayer = 0;
    private int skorComputer = 0;

    private JLabel lblSkor;
    private JLabel lblPilihanPlayer;
    private JLabel lblPilihanComputer;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Quiz_2 frame = new Quiz_2();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Quiz_2() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 520, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null); // absolute layout

        Font fontBold = new Font("SansSerif", Font.BOLD, 12);

        JLabel lblSkorJudul = new JLabel("SKOR", SwingConstants.CENTER);
        lblSkorJudul.setFont(fontBold);
        lblSkorJudul.setBounds(170, 15, 180, 20);
        contentPane.add(lblSkorJudul);

        lblSkor = new JLabel("0   -   0", SwingConstants.CENTER);
        lblSkor.setFont(fontBold);
        lblSkor.setBounds(170, 35, 180, 20);
        contentPane.add(lblSkor);

        JLabel lblPlayer = new JLabel("PLAYER");
        lblPlayer.setFont(fontBold);
        lblPlayer.setBounds(20, 55, 100, 20);
        contentPane.add(lblPlayer);

        JLabel lblComputer = new JLabel("COMPUTER", SwingConstants.RIGHT);
        lblComputer.setFont(fontBold);
        lblComputer.setBounds(390, 55, 100, 20);
        contentPane.add(lblComputer);

        JButton btnBatu = new JButton("BATU");
        btnBatu.setBounds(20, 85, 100, 22);
        btnBatu.addActionListener(e -> mulaiRonde("batu"));
        contentPane.add(btnBatu);

        JButton btnGunting = new JButton("GUNTING");
        btnGunting.setBounds(20, 135, 100, 22);
        btnGunting.addActionListener(e -> mulaiRonde("gunting"));
        contentPane.add(btnGunting);

        JButton btnKertas = new JButton("KERTAS");
        btnKertas.setBounds(20, 190, 100, 22);
        btnKertas.addActionListener(e -> mulaiRonde("kertas"));
        contentPane.add(btnKertas);

        lblPilihanPlayer = new JLabel("", SwingConstants.CENTER);
        lblPilihanPlayer.setFont(fontBold);
        lblPilihanPlayer.setBounds(130, 135, 100, 22);
        contentPane.add(lblPilihanPlayer);

        lblPilihanComputer = new JLabel("", SwingConstants.CENTER);
        lblPilihanComputer.setFont(fontBold);
        lblPilihanComputer.setBounds(290, 135, 100, 22);
        contentPane.add(lblPilihanComputer);
    }

    private void mulaiRonde(String pilihanPlayer) {
        String pilihanComputer = PILIHAN[random.nextInt(3)];

        lblPilihanPlayer.setText(pilihanPlayer);
        lblPilihanComputer.setText(pilihanComputer);

        String hasil;
        if (pilihanPlayer.equals(pilihanComputer)) {
            hasil = "DRAW";
        } else if ((pilihanPlayer.equals("batu") && pilihanComputer.equals("gunting"))
                || (pilihanPlayer.equals("gunting") && pilihanComputer.equals("kertas"))
                || (pilihanPlayer.equals("kertas") && pilihanComputer.equals("batu"))) {
            skorPlayer++;
            hasil = "PLAYER WINS";
        } else {
            skorComputer++;
            hasil = "COMPUTER WINS";
        }

        lblSkor.setText(skorPlayer + "   -   " + skorComputer);
        JOptionPane.showMessageDialog(this, hasil);
    }
}