package latihan;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/data_penyewaan";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234567890";

    @SuppressWarnings("CallToPrintStackTrace")
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("❌ KONEKSI DATABASE GAGAL");
            e.printStackTrace();
            return null;
        }
    }
}
