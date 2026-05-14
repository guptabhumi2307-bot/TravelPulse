package com.tourpackage;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BookingModule extends JPanel implements ActionListener, KeyListener {

    JComboBox<String> comboPack;
    JTextField tfDate, tfPersons, tfMobile, tfEmail, tfPrice;
    JButton btnConfirm, btnCancel;

    String loggedInUser;

    Color bgColor = new Color(240, 242, 245);
    Color primaryBlue = new Color(24, 119, 242);

    int packagePrice = 0;

    public BookingModule(String username) {

        this.loggedInUser = username;

        setLayout(new BorderLayout());

        // ================= MAIN BACKGROUND =================

        setBackground(new Color(230, 236, 245));

        // ================= WRAPPER =================

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(new Color(230, 236, 245));

        // ================= BOOKING CARD =================

        JPanel bookingCard = new JPanel();

        bookingCard.setPreferredSize(new Dimension(650, 720));

        bookingCard.setLayout(null);

        // THEME COLOR
        bookingCard.setBackground(new Color(0, 51, 102));

        bookingCard.setBorder(new CompoundBorder(
                new LineBorder(new Color(200,200,200),1,true),
                new EmptyBorder(20,20,20,20)
        ));

        // ================= TITLE =================

        JLabel heading = new JLabel("Book Package");
        heading.setFont(new Font("SansSerif", Font.BOLD, 34));
        heading.setForeground(Color.WHITE);
        heading.setBounds(210, 30, 300, 40);
        bookingCard.add(heading);

        JLabel subHeading = new JLabel("Plan your next adventure");
        subHeading.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subHeading.setForeground(new Color(230,230,230));
        subHeading.setBounds(210, 75, 300, 25);
        bookingCard.add(subHeading);

        // ================= LABELS =================

        Font labelFont = new Font("SansSerif", Font.BOLD, 16);

        JLabel lblPackage = new JLabel("Select Package");
        lblPackage.setFont(labelFont);
        lblPackage.setForeground(Color.WHITE);
        lblPackage.setBounds(80, 140, 200, 25);
        bookingCard.add(lblPackage);

        JLabel lblDate = new JLabel("Travel Date");
        lblDate.setFont(labelFont);
        lblDate.setForeground(Color.WHITE);
        lblDate.setBounds(80, 220, 200, 25);
        bookingCard.add(lblDate);

        JLabel lblPersons = new JLabel("Travelers");
        lblPersons.setFont(labelFont);
        lblPersons.setForeground(Color.WHITE);
        lblPersons.setBounds(80, 300, 200, 25);
        bookingCard.add(lblPersons);

        JLabel lblMobile = new JLabel("Mobile Number");
        lblMobile.setFont(labelFont);
        lblMobile.setForeground(Color.WHITE);
        lblMobile.setBounds(80, 380, 200, 25);
        bookingCard.add(lblMobile);

        JLabel lblEmail = new JLabel("Email Address");
        lblEmail.setFont(labelFont);
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setBounds(80, 460, 200, 25);
        bookingCard.add(lblEmail);

        JLabel lblPrice = new JLabel("Total Price");
        lblPrice.setFont(labelFont);
        lblPrice.setForeground(Color.WHITE);
        lblPrice.setBounds(80, 540, 200, 25);
        bookingCard.add(lblPrice);

        // ================= FIELDS =================

        comboPack = new JComboBox<>(new String[]{
                "Manali Special",
                "Goa Beach Fun",
                "Kerala Backwaters",
                "Rajasthan Royal",
                "Paris Escape",
                "Swiss Alps", 
                "New York Explorer", 
                "Dubai Luxury Tour"
        });

        comboPack.setBounds(80, 170, 480, 45);
        comboPack.setFont(new Font("SansSerif", Font.PLAIN, 15));
        bookingCard.add(comboPack);

        tfDate = createField();
        tfDate.setBounds(80, 250, 480, 45);
        bookingCard.add(tfDate);

        tfPersons = createField();
        tfPersons.setBounds(80, 330, 480, 45);
        tfPersons.addKeyListener(this);
        bookingCard.add(tfPersons);

        tfMobile = createField();
        tfMobile.setBounds(80, 410, 480, 45);
        bookingCard.add(tfMobile);

        tfEmail = createField();
        tfEmail.setBounds(80, 490, 480, 45);
        bookingCard.add(tfEmail);

        tfPrice = createField();
        tfPrice.setBounds(80, 570, 480, 45);

        tfPrice.setEditable(false);

        tfPrice.setBackground(new Color(245,245,245));

        tfPrice.setFont(new Font("SansSerif", Font.BOLD, 16));

        bookingCard.add(tfPrice);

        // ================= BUTTONS =================

        btnConfirm = new JButton("CONFIRM BOOKING");

        btnConfirm.setBounds(80, 640, 300, 48);

        btnConfirm.setBackground(Color.WHITE);

        btnConfirm.setForeground(new Color(24, 119, 242));

        btnConfirm.setFocusPainted(false);

        btnConfirm.setFont(new Font("SansSerif", Font.BOLD, 16));

        btnConfirm.addActionListener(this);

        bookingCard.add(btnConfirm);

        btnCancel = new JButton("CANCEL");

        btnCancel.setBounds(410, 640, 150, 48);

        btnCancel.setBackground(new Color(220, 53, 69));

        btnCancel.setForeground(Color.WHITE);

        btnCancel.setFocusPainted(false);

        btnCancel.setFont(new Font("SansSerif", Font.BOLD, 16));

        btnCancel.addActionListener(this);

        bookingCard.add(btnCancel);

        // ================= ADD =================

        wrapper.add(bookingCard);

        add(wrapper, BorderLayout.CENTER);
    }

    // ================= CREATE FIELD =================

    private JTextField createField() {

        JTextField field = new JTextField();

        field.setFont(new Font("SansSerif", Font.PLAIN, 15));

        field.setBorder(new CompoundBorder(
                new LineBorder(new Color(210,210,210),1,true),
                new EmptyBorder(5,10,5,10)
        ));

        return field;
    }

    // ================= PRICE CALCULATION =================

    private void calculatePrice() {

        String selected = (String) comboPack.getSelectedItem();

        switch (selected) {

            case "Manali Special":
                packagePrice = 8999;
                break;

            case "Goa Beach Fun":
                packagePrice = 11999;
                break;

            case "Kerala Backwaters":
                packagePrice = 14999;
                break;

            case "Rajasthan Royal":
                packagePrice = 17999;
                break;
            case "Paris Escape":
            	packagePrice = 85000;
                break;
            case "Swiss Alps":
            	packagePrice = 120000;
                break;
            case "Newyork Explorer":
            	packagePrice = 145000;
                break;
            case "Dubai Luxury Tour":
            	packagePrice = 75000;
                break;
            	
        }

        try {

            int persons = Integer.parseInt(tfPersons.getText());

            int total = persons * packagePrice;

            tfPrice.setText("₹ " + total);

        } catch (Exception e) {

            tfPrice.setText("");
        }
    }

    // ================= ACTION =================

 // ================= ACTION =================

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnConfirm) {

            if (tfDate.getText().isEmpty()
                    || tfPersons.getText().isEmpty()
                    || tfMobile.getText().isEmpty()
                    || tfEmail.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all details!"
                );

                return;
            }

            try {

                Conn c = new Conn();

                String query =
                        "INSERT INTO bookings " +
                        "(username, package_name, travel_date, total_travelers, mobile_number, email, total_price, status) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = c.c.prepareStatement(query);

                ps.setString(1, loggedInUser);
                ps.setString(2, (String) comboPack.getSelectedItem());
                ps.setString(3, tfDate.getText());
                ps.setString(4, tfPersons.getText());
                ps.setString(5, tfMobile.getText());
                ps.setString(6, tfEmail.getText());
                ps.setString(7, tfPrice.getText());
                ps.setString(8, "Upcoming");

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                        this,
                        "Booking Confirmed!\nRedirecting to Payment..."
                );

                // ================= OPEN PAYMENT MODULE =================

                JFrame paymentFrame = new JFrame("Payment Module");

                paymentFrame.setSize(700, 500);
                paymentFrame.setLocationRelativeTo(null);
                paymentFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                JPanel paymentPanel = new JPanel();
                paymentPanel.setLayout(null);
                paymentPanel.setBackground(Color.WHITE);

                JLabel heading = new JLabel("Payment Gateway");
                heading.setFont(new Font("SansSerif", Font.BOLD, 28));
                heading.setBounds(220, 30, 300, 40);
                paymentPanel.add(heading);

                JLabel lblAmount = new JLabel("Total Amount:");
                lblAmount.setFont(new Font("SansSerif", Font.BOLD, 18));
                lblAmount.setBounds(80, 120, 200, 30);
                paymentPanel.add(lblAmount);

                JTextField tfAmount = new JTextField(tfPrice.getText());
                tfAmount.setBounds(250, 120, 250, 35);
                tfAmount.setEditable(false);
                paymentPanel.add(tfAmount);

                JLabel lblMethod = new JLabel("Payment Method:");
                lblMethod.setFont(new Font("SansSerif", Font.BOLD, 18));
                lblMethod.setBounds(80, 190, 200, 30);
                paymentPanel.add(lblMethod);

                String methods[] = {
                        "Credit Card",
                        "Debit Card",
                        "UPI",
                        "Net Banking"
                };

                JComboBox<String> comboMethod =
                        new JComboBox<>(methods);

                comboMethod.setBounds(250, 190, 250, 35);
                paymentPanel.add(comboMethod);

                JButton btnPay = new JButton("PAY NOW");

                btnPay.setBounds(250, 300, 180, 45);
                btnPay.setBackground(primaryBlue);
                btnPay.setForeground(Color.WHITE);
                btnPay.setFont(new Font("SansSerif", Font.BOLD, 16));

                paymentPanel.add(btnPay);

                // ================= PAYMENT BUTTON =================

                btnPay.addActionListener(new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        JOptionPane.showMessageDialog(
                                paymentFrame,
                                "Payment Successful!\nEnjoy Your Trip."
                        );

                        paymentFrame.dispose();

                        tfDate.setText("");
                        tfPersons.setText("");
                        tfMobile.setText("");
                        tfEmail.setText("");
                        tfPrice.setText("");
                    }
                });

                paymentFrame.add(paymentPanel);

                paymentFrame.setVisible(true);

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Database Error!"
                );
            }
        }

        // ================= CANCEL BUTTON =================

        if (e.getSource() == btnCancel) {

            tfDate.setText("");
            tfPersons.setText("");
            tfMobile.setText("");
            tfEmail.setText("");
            tfPrice.setText("");
        }
    }

	@Override
	public void keyTyped(KeyEvent e) {
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		
	calculatePrice();
	}
}