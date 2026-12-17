/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pl_finals;

/**
 *
 * @author Ram Seguin
 * 
 */

import java.sql.*;

public class PL_Finals {
    // This is your connection method
    public static Connection connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/PL_Finals", "root", "");
        } catch (Exception e) {
            System.out.println("Connection Error: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        // This launches your JFrame
        new MainFrame().setVisible(true);
    }
}
