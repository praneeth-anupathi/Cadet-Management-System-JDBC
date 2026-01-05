package com.codegnan.factory;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * JDBC Connection Factory
 */
public class ConnectionFactory {

    private static final String URL =
    		"jdbc:mysql://localhost:3306/jfs_44";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "tiger"; // change if needed

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}