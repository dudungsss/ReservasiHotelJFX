package com.dudung;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    // Sesuaikan username & password sama postgres kamu
    private static final String URL = "jdbc:postgresql://localhost:5432/hotel_db";
    private static final String USER = "postgres"; 
    private static final String PASSWORD = "HAYOO APAA"; // Ganti password postgres lu di sini!

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Gagal konek ke Database!");
            e.printStackTrace();
            return null;
        }
    }
}
