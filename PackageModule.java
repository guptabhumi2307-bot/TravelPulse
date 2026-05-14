package com.tourpackage;

import javax.swing.*;
import java.awt.*;

public class PackageModule extends JPanel {

    private final Color bg = new Color(245, 247, 250);
    private final Color blue = new Color(24, 119, 242);

    public PackageModule() {

        setLayout(new BorderLayout());
        setBackground(bg);

        add(createHeader(), BorderLayout.NORTH);

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(bg);

        addSection(main, "Indian Destinations", new String[][]{
                {"Manali Special", "3D / 2N", "₹ 8,999", "images/manali.jpg", "Mountains • Snow • Adventure"},
                {"Goa Beach Fun", "4D / 3N", "₹ 12,500", "images/goa.jpg", "Beach • Party • Seafood"},
                {"Kerala Backwaters", "5D / 4N", "₹ 15,900", "images/kerala.jpg", "Nature • Houseboat • Relax"},
                {"Rajasthan Royal", "6D / 5N", "₹ 18,000", "images/jaipur.jpg", "Forts • Culture • Desert"}
        });

        addSection(main, "Foreign Destinations", new String[][]{
                {"Paris Escape", "5D / 4N", "₹ 85,000", "images/paris.jfif", "Eiffel Tower • Romance • Luxury"},
                {"Swiss Alps", "7D / 6N", "₹ 1,20,000", "images/switzerland.jfif", "Snow • Mountains • Scenic"},
                {"New York Explorer", "6D / 5N", "₹ 1,45,000", "images/newyork.jfif", "City • Shopping • Skyline"},
                {"Dubai Luxury Tour", "5D / 4N", "₹ 78,000", "images/dubai.jfif", "Luxury • Desert • Shopping"}
        });

        JScrollPane sp = new JScrollPane(main);
        sp.setBorder(null);
        sp.getVerticalScrollBar().setUnitIncrement(18);
        sp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(sp, BorderLayout.CENTER);
    }

    // ================= HEADER =================

    private JPanel createHeader() {

        JPanel top = new JPanel(new BorderLayout());

        top.setBackground(bg);
        top.setBorder(BorderFactory.createEmptyBorder(25, 35, 15, 35));

        JLabel title = new JLabel("Explore Premium Tour Packages");
        title.setFont(new Font("SansSerif", Font.BOLD, 30));

        JLabel sub = new JLabel("Discover unforgettable destinations around the world");
        sub.setForeground(Color.GRAY);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 16));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        text.add(title);
        text.add(Box.createRigidArea(new Dimension(0, 8)));
        text.add(sub);

        top.add(text, BorderLayout.WEST);

        return top;
    }

    // ================= SECTION =================

    private void addSection(JPanel parent, String title, String[][] packages) {

        JLabel heading = new JLabel(title, SwingConstants.CENTER);

        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        heading.setFont(new Font("SansSerif", Font.BOLD, 26));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 25));

        panel.setBackground(bg);

        for (String[] p : packages) {
            panel.add(createPackageCard(
                    p[0], p[1], p[2], p[3], p[4]
            ));
        }

        parent.add(heading);
        parent.add(panel);
    }

    // ================= PACKAGE CARD =================

    private JPanel createPackageCard(
            String name,
            String duration,
            String price,
            String path,
            String tags
    ) {

        JPanel card = new JPanel(new BorderLayout());

        card.setPreferredSize(new Dimension(270, 400));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(0, 0, 10, 0)
        ));

        JLabel image = loadImage(path, name);

        JPanel info = new JPanel();

        info.setOpaque(false);
        info.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

        JLabel lblName = new JLabel(name);
        lblName.setFont(new Font("SansSerif", Font.BOLD, 20));

        JLabel lblDuration = new JLabel("⏱ " + duration);
        lblDuration.setForeground(Color.GRAY);

        JLabel lblTags = new JLabel(
                "<html><font color='gray'>" + tags + "</font></html>"
        );

        JLabel lblPrice = new JLabel(price);

        lblPrice.setForeground(blue);
        lblPrice.setFont(new Font("SansSerif", Font.BOLD, 24));

        JButton btn = new JButton("VIEW DETAILS");

        btn.setBackground(blue);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setMaximumSize(new Dimension(140, 45));

        info.add(lblName);
        info.add(gap(8));
        info.add(lblDuration);
        info.add(gap(10));
        info.add(lblTags);
        info.add(Box.createVerticalGlue());

        JPanel bottom = new JPanel(new BorderLayout());

        bottom.setOpaque(false);

        bottom.add(lblPrice, BorderLayout.WEST);
        bottom.add(btn, BorderLayout.EAST);

        info.add(gap(20));
        info.add(bottom);

        card.add(image, BorderLayout.NORTH);
        card.add(info, BorderLayout.CENTER);

        return card;
    }

    // ================= IMAGE =================

    private JLabel loadImage(String path, String name) {

        JLabel label = new JLabel();

        label.setPreferredSize(new Dimension(300, 190));

        try {

            Image img = new ImageIcon(path).getImage()
                    .getScaledInstance(300, 190, Image.SCALE_SMOOTH);

            label.setIcon(new ImageIcon(img));

        } catch (Exception e) {

            label.setText(
                    "<html><center>Image Missing<br>" + name + "</center></html>"
            );

            label.setHorizontalAlignment(SwingConstants.CENTER);

            label.setOpaque(true);
            label.setBackground(new Color(225, 225, 225));
        }

        return label;
    }

    // ================= GAP =================

    private Component gap(int h) {
        return Box.createRigidArea(new Dimension(0, h));
    }
}