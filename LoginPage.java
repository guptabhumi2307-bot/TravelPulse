package com.tourpackage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPage extends JFrame implements ActionListener {
    
    JTextField tfUsername;
    JPasswordField tfPassword;
    JButton btnLogin, btnSignup;
    Color primaryBlue = new Color(24, 119, 242);

    public LoginPage() {
        setTitle("TravelPulse - Login Page");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // --- LEFT SIDE: IMAGE PANEL ---
        JPanel leftPanel = new JPanel();
        leftPanel.setBounds(0, 0, 450, 500);
        leftPanel.setLayout(null);
        add(leftPanel);

        JLabel bgImage = new JLabel();
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("images/dashboard.jpg"));
            Image i2 = i1.getImage().getScaledInstance(450, 500, Image.SCALE_SMOOTH);
            bgImage.setIcon(new ImageIcon(i2));
        } catch (Exception e) {
            leftPanel.setBackground(new Color(0, 51, 102));
        }
        bgImage.setBounds(0, 0, 450, 500);
        leftPanel.add(bgImage);

        // --- RIGHT SIDE: FORM ---
        JLabel lblHeading = new JLabel("Welcome Back!");
        lblHeading.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblHeading.setBounds(500, 60, 300, 40);
        add(lblHeading);

        JLabel lblUser = new JLabel("Username");
        lblUser.setBounds(500, 150, 100, 20);
        add(lblUser);

        tfUsername = new JTextField();
        tfUsername.setBounds(500, 180, 330, 35);
        tfUsername.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(tfUsername);

        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(500, 230, 100, 20);
        add(lblPass);

        tfPassword = new JPasswordField();
        tfPassword.setBounds(500, 260, 330, 35);
        tfPassword.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(tfPassword);

        btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(500, 350, 330, 40);
        btnLogin.setBackground(primaryBlue);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnLogin.addActionListener(this);
        add(btnLogin);

        JLabel lblNoAccount = new JLabel("Don't have an account?");
        lblNoAccount.setBounds(550, 410, 150, 20);
        add(lblNoAccount);

        // --- REDIRECT BUTTON ---
        btnSignup = new JButton("Sign Up");
        btnSignup.setBounds(700, 410, 80, 20);
        btnSignup.setForeground(primaryBlue);
        btnSignup.setContentAreaFilled(false);
        btnSignup.setBorderPainted(false);
        btnSignup.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSignup.addActionListener(this); // Action listener attached
        add(btnSignup);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnLogin) {
            // Login Logic
            String user = tfUsername.getText();
            String pass = new String(tfPassword.getPassword());
            try {
                Conn c = new Conn();
                String query = "SELECT * FROM users WHERE username = ? AND password = ?";
                PreparedStatement ps = c.c.prepareStatement(query);
                ps.setString(1, user);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();
                String username = tfUsername.getText();
                if (rs.next()) {
                    setVisible(false);
                    new MainDashboard(username); 
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Login");
                }
            } catch (Exception e) { e.printStackTrace(); }
            
        } else if (ae.getSource() == btnSignup) {
            // --- REDIRECT LOGIC ---
            this.setVisible(false);     // Close Login Window
            new SignUpPage();           // Open Signup Window
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}