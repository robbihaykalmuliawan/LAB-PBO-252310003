package Praktikum8;

import java.awt.EventQueue;
import java.awt.TextField;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

public class AppWindow extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel LoginButton;
	private JTextField UsernameField;
	private JPasswordField passwordField;
	private String username="JadenHandsome";
	private String password="123";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppWindow frame = new AppWindow();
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
	public AppWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		LoginButton = new JPanel();
		LoginButton.setBackground(new Color(192, 192, 192));
		LoginButton.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(LoginButton);
		LoginButton.setLayout(null);
		
		JLabel Username = new JLabel("Username");
		Username.setBounds(29, 27, 72, 21);
		LoginButton.add(Username);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(29, 58, 44, 12);
		LoginButton.add(lblNewLabel_1);
		
		UsernameField = new JTextField();
		UsernameField.setBounds(90, 28, 96, 18);
		LoginButton.add(UsernameField);
		UsernameField.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(90, 55, 96, 18);
		LoginButton.add(passwordField);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBounds(90, 83, 96, 21);
		LoginButton.add(btnNewButton);

	}
	private void handleLogin () {
		String inputusername = UsernameField.getText();
		String inputpassword = new String(passwordField.getPassword());
		
		if (username.equals(inputusername) && password.equals(inputpassword)) {
			JOptionPane.showMessageDialog(this, "Login berhasil!");
			
			return;
		}
		
		JOptionPane.showMessageDialog(this, "Identitas Salah!");
			}
			
		}
