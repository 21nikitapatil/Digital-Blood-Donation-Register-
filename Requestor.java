import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Requestor {
    public static void addRequest(String name, String bloodGroup, String contact, String location) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO requests (name, blood_group, contact, location) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, bloodGroup);
            stmt.setString(3, contact);
            stmt.setString(4, location);
            stmt.executeUpdate();
            System.out.println("🩸 Blood request submitted.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void findMatches(String bloodGroup, String location) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM donors WHERE blood_group = ? AND location = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, bloodGroup);
            stmt.setString(2, location);
            ResultSet rs = stmt.executeQuery();

            System.out.println("🔍 Matching Donors:");
            while (rs.next()) {
                System.out.println(rs.getString("name") + " - " + rs.getString("contact"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}