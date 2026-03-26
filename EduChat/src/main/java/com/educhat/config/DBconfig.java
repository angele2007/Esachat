package com.educhat.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbconfig {

      private static final String URL      = "jdbc:mysql://localhost:3306/esachat_db";
    private static final String USER     = "root";
    private static final String PASSWORD = ""; // ton mot de passe WAMP ici

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
}
