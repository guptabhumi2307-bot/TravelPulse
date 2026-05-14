package com.tourpackage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SignUpPage extends JFrame implements ActionListener {

    JTextField tfName, tfEmail, tfUsername;
    JPasswordField tfPassword;
    JButton btnCreate, btnBack;
    Color primaryBlue = new Color(24, 119, 242);

    public SignUpPage() {
        setTitle("TravelPulse - Create Account");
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
            // Using a different travel image for signup to keep it fresh
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/signup_bg.jpg"));
            Image i2 = i1.getImage().getScaledInstance(450, 500, Image.SCALE_SMOOTH);
            bgImage.setIcon(new ImageIcon(i2));
        } catch (Exception e) {
            leftPanel.setBackground(new Color(33, 37, 41)); // Dark fallback
        }
        bgImage.setBounds(0, 0, 450, 500);
        leftPanel.add(bgImage);

        // --- RIGHT SIDE: SIGNUP FORM ---
        JLabel lblHeading = new JLabel("Join the Journey");
        lblHeading.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblHeading.setBounds(500, 30, 300, 40);
        add(lblHeading);

        // Full Name
        JLabel lblName = new JLabel("Full Name");
        lblName.setBounds(500, 85, 100, 20);
        add(lblName);

        tfName = new JTextField();
        tfName.setBounds(500, 110, 330, 35);
        tfName.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(tfName);

        // Email
        JLabel lblEmail = new JLabel("Email Address");
        lblEmail.setBounds(500, 155, 100, 20);
        add(lblEmail);

        tfEmail = new JTextField();
        tfEmail.setBounds(500, 180, 330, 35);
        tfEmail.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(tfEmail);

        // Username
        JLabel lblUser = new JLabel("Username");
        lblUser.setBounds(500, 225, 100, 20);
        add(lblUser);

        tfUsername = new JTextField();
        tfUsername.setBounds(500, 250, 330, 35);
        tfUsername.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(tfUsername);

        // Password
        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(500, 295, 100, 20);
        add(lblPass);

        tfPassword = new JPasswordField();
        tfPassword.setBounds(500, 320, 330, 35);
        tfPassword.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(tfPassword);

        // Create Account Button
        btnCreate = new JButton("CREATE ACCOUNT");
        btnCreate.setBounds(500, 380, 330, 40);
        btnCreate.setBackground(primaryBlue);
        btnCreate.setForeground(Color.WHITE);
        btnCreate.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnCreate.setFocusPainted(false);
        btnCreate.addActionListener(this);
        add(btnCreate);

        // Back to Login
        btnBack = new JButton("Already have an account? Login");
        btnBack.setBounds(500, 430, 330, 20);
        btnBack.setForeground(Color.GRAY);
        btnBack.setContentAreaFilled(false);
        btnBack.setBorderPainted(false);
        btnBack.addActionListener(this);
        add(btnBack);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnCreate) {
            String name = tfName.getText();
            String email = tfEmail.getText();
            String user = tfUsername.getText();
            String pass = new String(tfPassword.getPassword());

            // 1. Basic Validation - FIXED BRACES HERE
            if (name.isEmpty() || email.isEmpty() || user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
                return;
            } // <--- Added this closing brace

            // 2. Database Logic
            try {
                Conn c = new Conn();
                String query = "INSERT INTO users (username, password, full_name, email) VALUES (?, ?, ?, ?)";
                
                // Using PreparedStatement from your Conn's connection 'c'
                PreparedStatement ps = c.c.prepareStatement(query);
                ps.setString(1, user);
                ps.setString(2, pass);
                ps.setString(3, name);
                ps.setString(4, email);

                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Account Created Successfully!");
                setVisible(false);
                new LoginPage(); 
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: Username might already exist.");
                e.printStackTrace();
            }
            
        } else if (ae.getSource() == btnBack) {
            setVisible(false);
            new LoginPage();
        }
    } // <--- Added this closing brace for the method

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        new SignUpPage();
    }
}