package com.tourpackage;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class HistoryModule extends JPanel {

    JTable table;
    DefaultTableModel model;
    String loggedInUser;

    Color bgColor = new Color(245, 246, 248);

    public HistoryModule(String username) {

        this.loggedInUser = username;

        setLayout(null);
        setBackground(bgColor);

        // ================= TITLE =================
        JLabel title = new JLabel("My Booking History");
        title.setBounds(35, 35, 500, 40);
        title.setFont(new Font("SansSerif", Font.BOLD, 32));

        add(title);

        // ================= REFRESH BUTTON =================
        JButton btnRefresh = new JButton("Refresh Data");

        btnRefresh.setBounds(1420, 35, 145, 40);
        btnRefresh.setFocusPainted(false);
        btnRefresh.setBackground(Color.WHITE);
        btnRefresh.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnRefresh.setBorder(
                BorderFactory.createLineBorder(
                        new Color(180, 180, 180)
                )
        );

        add(btnRefresh);

        // ================= TABLE =================
        String columns[] = {
                "ID",
                "Package Name",
                "Travel Date",
                "Travelers",
                "Status"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        // ================= TABLE DESIGN =================
        table.setRowHeight(50);
        table.setFont(new Font("SansSerif", Font.PLAIN, 17));
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(230, 230, 230));
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(220, 235, 255));
        table.setIntercellSpacing(new Dimension(0, 1));

        JTableHeader header = table.getTableHeader();

        header.setBackground(new Color(22, 25, 32));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 17));
        header.setPreferredSize(new Dimension(100, 45));

        // ================= CENTER ALIGN =================
        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();

        center.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {

            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);
        }

        // ================= COLUMN WIDTH =================
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(400);
        table.getColumnModel().getColumn(2).setPreferredWidth(220);
        table.getColumnModel().getColumn(3).setPreferredWidth(180);
        table.getColumnModel().getColumn(4).setPreferredWidth(180);

        // ================= SCROLL PANE =================
        JScrollPane sp = new JScrollPane(table);

        sp.setBounds(35, 100, 1540, 650);

        sp.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 220, 220)
                )
        );

        sp.getViewport().setBackground(Color.WHITE);

        add(sp);

        // ================= LOAD DATA =================
        loadData();

        // ================= REFRESH =================
        btnRefresh.addActionListener(e -> loadData());
    }

    // ================= LOAD BOOKINGS =================
    public void loadData() {

        model.setRowCount(0);

        try {

            Conn c = new Conn();

            String query =
                    "SELECT id, package_name, travel_date, total_travelers, status " +
                    "FROM bookings WHERE username = ?";

            PreparedStatement ps =
                    c.c.prepareStatement(query);

            ps.setString(1, loggedInUser);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id"),
                        rs.getString("package_name"),
                        rs.getString("travel_date"),
                        rs.getInt("total_travelers"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}