package com.tourpackage;

import java.sql.*;

public class Conn {
  public Connection c;
    public Statement s;

    public Conn() {
        try {
         
            Class.forName("com.mysql.cj.jdbc.Driver");

            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/travel_db", 
                "root", 
                "bhumi2307"
            );
         s = c.createStatement();

        } catch (Exception e) {
           
            System.out.println("Error: Could not connect to the database.");
            e.printStackTrace();
        }
    }
}