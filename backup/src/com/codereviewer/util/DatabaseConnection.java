package com.codereviewer.util;

import java.sql.Connection;

public class DatabaseConnection {
    public static Connection getConnection() {
        System.out.println("⚠ Database disabled for demo");
        return null;
    }
    
    public static void closeConnection() {
        // Do nothing
    }
}
