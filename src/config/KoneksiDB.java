package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    private static final String URL = "jdbc:postgresql://localhost:5432/db_bioskop";
    private static final String USER = "postgres";
    private static final String PASS = "aflah218";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Method main sementara hanya untuk mengetes apakah koneksi berhasil
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("BERHASIL TERHUBUNG KE DATABASE db_bioskop!");
            }
        } catch (SQLException e) {
            System.out.println("GAGAL KONEKSI: " + e.getMessage());
        }
    }
}