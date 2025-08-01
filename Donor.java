import java.sql.Connection;
import java.sql.PreparedStatement;

public class Donor {
    public static void register(String name, int age, String bloodGroup, String contact, String location) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO donors (name, age, blood_group, contact, location) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, bloodGroup);
            stmt.setString(4, contact);
            stmt.setString(5, location);
            stmt.executeUpdate();
            System.out.println("✅ Donor registered.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}