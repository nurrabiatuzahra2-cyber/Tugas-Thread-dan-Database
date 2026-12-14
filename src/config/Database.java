
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private static final String URL =
        "jdbc:mysql://localhost:3306/movie_watchlist";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Koneksi Database Berhasil!");

            return conn;

        } catch (SQLException e) {
            System.out.println("Koneksi Database Gagal!");
            e.printStackTrace();

            return null;
        }
    }
}