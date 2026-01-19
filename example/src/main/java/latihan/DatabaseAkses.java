package latihan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DatabaseAkses {

    // ================= INSERT =================
    @SuppressWarnings("CallToPrintStackTrace")
    public boolean insertData(String nama, int jumlah, int totalHarga, String namaBarang) {

        String sql = "INSERT INTO data (nama, jumlah, total_harga, nama_barang, deleted) VALUES (?, ?, ?, ?, 0)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama);
            ps.setInt(2, jumlah);
            ps.setInt(3, totalHarga);
            ps.setString(4, namaBarang);

            int affected = ps.executeUpdate();
            System.out.println("✅ INSERT rows = " + affected);

            return affected > 0;

        } catch (SQLException e) {
            System.out.println("❌ GAGAL INSERT KE DATABASE");
            e.printStackTrace();
            return false;
        }
    }

    // ================= SELECT =================
    public static ObservableList<DataModel> getAllAktif() {

        ObservableList<DataModel> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM data WHERE deleted = 0";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new DataModel(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getInt("jumlah"),
                        rs.getDouble("total_harga"),
                        rs.getString("nama_barang")
                ));
            }

        } catch (SQLException e) {
            System.out.println("❌ GAGAL SELECT");
        }

        return list;
    }

    // ================= UPDATE =================
    @SuppressWarnings("CallToPrintStackTrace")
    public static boolean updateData(int id, String nama, int jumlah, int total, String barang) {

        String sql = "UPDATE data SET nama=?, jumlah=?, total_harga=?, nama_barang=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama);
            ps.setInt(2, jumlah);
            ps.setInt(3, total);
            ps.setString(4, barang);
            ps.setInt(5, id);

            int affected = ps.executeUpdate();
            System.out.println("✅ UPDATE rows = " + affected);

            return affected > 0;

        } catch (SQLException e) {
            System.out.println("❌ GAGAL UPDATE DATABASE");
            e.printStackTrace();
            return false;
        }
    }

    // ================= DELETE =================
    @SuppressWarnings("CallToPrintStackTrace")
    public static boolean deleteData(int id) {

        String sql = "DELETE FROM data WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int affected = ps.executeUpdate();
            System.out.println("🗑 DELETE rows = " + affected);

            return affected > 0;

        } catch (SQLException e) {
            System.out.println("❌ GAGAL DELETE DATABASE");
            e.printStackTrace();
            return false;
        }
    }
}
