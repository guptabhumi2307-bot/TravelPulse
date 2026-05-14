package com.tourpackage;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.*;

public class MainDashboard extends JFrame implements ActionListener {

    private JPanel contentPanel;
    private CardLayout cardLayout;

    private JButton btnHome, btnPack, btnBook, btnHist, btnLogout;

    private final String loggedInUser;

    // COLORS
    private final Color primaryBlue = new Color(24, 119, 242);
    private final Color darkSidebar = new Color(33, 37, 41);
    private final Color bgGray = new Color(240, 242, 245);

    // FONTS
    private final Font titleFont = new Font("SansSerif", Font.BOLD, 22);
    private final Font normalFont = new Font("SansSerif", Font.PLAIN, 14);

    public MainDashboard(String username) {

        this.loggedInUser = username;

        setTitle("TravelPulse - Tour Package Booking System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.add(createModernHomePanel(), "HOME");
        contentPanel.add(new PackageModule(), "PACKAGES");
        contentPanel.add(new BookingModule(loggedInUser), "BOOKING_FORM");
        contentPanel.add(new HistoryModule(loggedInUser), "HISTORY_TABLE");

        add(contentPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // ================= HOME PANEL =================

    private JPanel createModernHomePanel() {

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(bgGray);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(bgGray);
        content.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        content.add(createBanner());
        content.add(gap(25));

        content.add(createStatsPanel());
        content.add(gap(30));

        JLabel popular = createSectionTitle("Popular Destinations");
        content.add(popular);
        content.add(gap(20));

        content.add(createDestinationPanel());
        content.add(gap(30));

        content.add(createInfoSection());
        content.add(gap(30));

        JLabel reviewTitle = createSectionTitle("Customer Reviews");
        content.add(reviewTitle);
        content.add(gap(20));

        content.add(createReviewSection());
        content.add(gap(30));

        content.add(createTravelTips());
        content.add(gap(20));

        content.add(createOfferPanel());

        JScrollPane sp = new JScrollPane(content);
        sp.setBorder(null);
        sp.getVerticalScrollBar().setUnitIncrement(16);

        main.add(sp, BorderLayout.CENTER);

        return main;
    }

    // ================= HEADER =================

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 65));
        header.setBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY)
        );

        JLabel logo = new JLabel("   TRAVEL EXPLORE WORLD");
        logo.setFont(new Font("SansSerif", Font.BOLD, 20));
        logo.setForeground(primaryBlue);

        header.add(logo, BorderLayout.WEST);

        JLabel user = new JLabel("Welcome, " + loggedInUser + " 👤");
        user.setFont(new Font("SansSerif", Font.BOLD, 14));

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 12));
        right.setOpaque(false);
        right.add(user);

        header.add(right, BorderLayout.EAST);

        return header;
    }

    // ================= SIDEBAR =================

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(new Dimension(240, 0));
        sidebar.setBackground(darkSidebar);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        sidebar.add(gap(30));

        btnHome = createSidebarBtn("Dashboard Overview");
        btnPack = createSidebarBtn("Browse Packages");
        btnBook = createSidebarBtn("Book a Trip");
        btnHist = createSidebarBtn("My Booking History");
        btnLogout = createSidebarBtn("Logout");

        for (JButton btn : new JButton[]{
                btnHome, btnPack, btnBook, btnHist
        }) {
            sidebar.add(btn);
        }

        sidebar.add(Box.createVerticalGlue());
        sidebar.add(btnLogout);
        sidebar.add(gap(20));

        return sidebar;
    }

    private JButton createSidebarBtn(String text) {

        JButton btn = new JButton("  " + text);

        btn.setMaximumSize(new Dimension(240, 50));
        btn.setFont(new Font("SansSerif", Font.PLAIN, 15));
        btn.setForeground(Color.WHITE);

        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);

        btn.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addActionListener(this);

        return btn;
    }

    // ================= BANNER =================

    private JPanel createBanner() {

        JPanel banner = new JPanel(new BorderLayout());

        banner.setPreferredSize(new Dimension(1200, 180));
        banner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));

        banner.setBackground(primaryBlue);

        banner.setBorder(
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        JLabel welcome = new JLabel(
                "<html><div style='color:white;'>"
                        + "<h1>Welcome Back, " + loggedInUser + " ✈</h1>"
                        + "<p style='font-size:16px;'>"
                        + "Explore dream destinations around the world."
                        + "</p></div></html>"
        );

        banner.add(welcome, BorderLayout.WEST);

        return banner;
    }

    // ================= STATS =================

    private JPanel createStatsPanel() {

        JPanel stats = new JPanel(new GridLayout(1, 4, 20, 0));

        stats.setOpaque(false);
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        stats.add(createStatCard("12", "Trips Booked", primaryBlue));
        stats.add(createStatCard("5", "Upcoming Tours", new Color(40, 167, 69)));
        stats.add(createStatCard("₹ 2.4L", "Total Spending", new Color(255, 140, 0)));
        stats.add(createStatCard("8", "Countries Visited", new Color(220, 53, 69)));

        return stats;
    }

    private JPanel createStatCard(String value, String text, Color color) {

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(cardBorder());

        JLabel lblValue = new JLabel(value);
        lblValue.setForeground(color);
        lblValue.setFont(new Font("SansSerif", Font.BOLD, 30));

        JLabel lblText = new JLabel(text);
        lblText.setFont(new Font("SansSerif", Font.PLAIN, 16));

        card.add(lblValue);
        card.add(gap(10));
        card.add(lblText);

        return card;
    }

    // ================= DESTINATION =================

    private JPanel createDestinationPanel() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));

        panel.setOpaque(false);

        panel.add(createMiniCard("Goa", "Beach Paradise", "images/goa.jpg"));
        panel.add(createMiniCard("Paris", "Romantic Escape", "images/paris.jfif"));
        panel.add(createMiniCard("Dubai", "Luxury Experience", "images/dubai.jfif"));
        panel.add(createMiniCard("Switzerland", "Snow Adventure", "images/switzerland.jfif"));

        return panel;
    }

    private JPanel createMiniCard(String title, String subtitle, String imagePath) {

        JPanel card = new JPanel() {

            Image img = new ImageIcon(imagePath).getImage();

            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                g2.drawImage(img, 0, 0, getWidth(), getHeight(), this);

                GradientPaint gp = new GradientPaint(
                        0, 0,
                        new Color(0, 0, 0, 40),
                        0, getHeight(),
                        new Color(0, 0, 0, 180)
                );

                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };

        card.setPreferredSize(new Dimension(280, 180));
        card.setOpaque(false);
        card.setLayout(new BorderLayout());

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel lblSub = new JLabel(subtitle);
        lblSub.setForeground(new Color(230, 230, 230));

        JButton explore = new JButton("Explore");

        explore.setBackground(primaryBlue);
        explore.setForeground(Color.WHITE);
        explore.setFocusPainted(false);

        text.add(lblTitle);
        text.add(gap(8));
        text.add(lblSub);
        text.add(gap(18));
        text.add(explore);

        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.add(text, BorderLayout.SOUTH);

        return card;
    }

    // ================= INFO SECTION =================

    private JPanel createInfoSection() {

        JPanel row = new JPanel(new GridLayout(1, 3, 20, 0));

        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 230));

        row.add(createInfoCard(
                "Recent Activities",
                new String[]{
                        "✔ Booked Goa Beach Fun Package",
                        "✔ Payment Completed for Dubai Tour",
                        "✔ Added Switzerland to Wishlist",
                        "✔ Viewed Kerala Backwaters Package"
                }
        ));

        row.add(createInfoCard(
                "Travel News",
                new String[]{
                        "✈ Dubai tourism rises by 25%",
                        "🌍 Europe visa rules updated",
                        "🏖 Goa ranked top beach destination",
                        "❄ Switzerland winter season begins"
                }
        ));

        row.add(createInfoCard(
                "Quick Travel Tips",
                new String[]{
                        "✔ Carry digital copies of documents",
                        "✔ Arrive 2 hours before flights",
                        "✔ Keep emergency cash",
                        "✔ Check weather before travel"
                }
        ));

        return row;
    }

    private JPanel createInfoCard(String title, String[] items) {

        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(cardBorder());

        JLabel lbl = new JLabel(title);
        lbl.setFont(titleFont);

        panel.add(lbl);
        panel.add(gap(15));

        for (String item : items) {
            panel.add(new JLabel(item));
            panel.add(gap(10));
        }

        return panel;
    }

    // ================= REVIEWS =================

    private JPanel createReviewSection() {

        JPanel panel = new JPanel(new GridLayout(1, 3, 20, 0));

        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));

        panel.add(createReviewCard(
                "Aarav Sharma",
                "★★★★★",
                "Amazing experience! The Goa trip was perfectly managed and the hotels were excellent."
        ));

        panel.add(createReviewCard(
                "Sophia Wilson",
                "★★★★★",
                "Loved the Switzerland package. Everything from flights to sightseeing was smooth."
        ));

        panel.add(createReviewCard(
                "Ritika Verma",
                "★★★★☆",
                "Very professional service and quick booking process. Highly recommended!"
        ));

        return panel;
    }

    private JPanel createReviewCard(String name, String rating, String review) {

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(cardBorder());

        JLabel lblName = new JLabel(name);
        lblName.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel lblRating = new JLabel(rating);
        lblRating.setForeground(new Color(255, 140, 0));

        JTextArea text = new JTextArea(review);

        text.setWrapStyleWord(true);
        text.setLineWrap(true);
        text.setEditable(false);
        text.setOpaque(false);

        card.add(lblName);
        card.add(gap(8));
        card.add(lblRating);
        card.add(gap(15));
        card.add(text);

        return card;
    }

    // ================= TIPS =================

    private JPanel createTravelTips() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(Color.WHITE);
        panel.setBorder(cardBorder());

        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        JLabel tips = new JLabel(
                "<html><h2>Travel Tips 💡</h2>"
                        + "<p>Always carry important documents, "
                        + "keep digital backups, and check weather updates before travelling.</p></html>"
        );

        panel.add(tips, BorderLayout.CENTER);

        return panel;
    }

    // ================= OFFER =================

    private JPanel createOfferPanel() {

        JPanel offer = new JPanel(new BorderLayout());

        offer.setBackground(new Color(255, 193, 7));

        offer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        offer.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel text = new JLabel(
                "<html><h2>Special Summer Offer ☀</h2>"
                        + "<p>Get 25% OFF on International Packages.</p></html>"
        );
        JButton claim = new JButton("CLAIM NOW");

        claim.setBackground(Color.BLACK);
        claim.setForeground(Color.WHITE);

        offer.add(text, BorderLayout.WEST);
        offer.add(claim, BorderLayout.EAST);

        return offer;
    }

    // ================= HELPERS =================

    private JLabel createSectionTitle(String text) {

        JLabel lbl = new JLabel(text, SwingConstants.CENTER);

        lbl.setFont(new Font("SansSerif", Font.BOLD, 26));
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        return lbl;
    }

    private Component gap(int h) {
        return Box.createRigidArea(new Dimension(0, h));
    }

    private Border cardBorder() {

        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
    }
    // ================= ACTION =================
    @Override
    public void actionPerformed(ActionEvent e) {

        Object src = e.getSource();

        if (src == btnHome)
            cardLayout.show(contentPanel, "HOME");

        else if (src == btnPack)
            cardLayout.show(contentPanel, "PACKAGES");

        else if (src == btnBook)
            cardLayout.show(contentPanel, "BOOKING_FORM");

        else if (src == btnHist)
            cardLayout.show(contentPanel, "HISTORY_TABLE");

        else if (src == btnLogout) {

            setVisible(false);

            new LoginPage();
        }
    }
}