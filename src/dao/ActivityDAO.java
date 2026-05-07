package dao;
import db.DBConnection;
import java.sql.*;

public class ActivityDAO {

    // log with custom status
    public void log(String userName, String action, String status) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO activity(user_name,action,status) VALUES(?,?,?)")) {
            ps.setString(1, userName);
            ps.setString(2, action);
            ps.setString(3, status);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public String getAll() {
        StringBuilder json = new StringBuilder("[");
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT * FROM activity ORDER BY activity_date DESC")) {
            boolean first = true;
            while (rs.next()) {
                if (!first) json.append(",");
                json.append("{")
                    .append("\"id\":").append(rs.getInt("id")).append(",")
                    .append("\"user_name\":\"").append(rs.getString("user_name")).append("\",")
                    .append("\"action\":\"").append(rs.getString("action")).append("\",")
                    .append("\"status\":\"").append(rs.getString("status")).append("\",")
                    .append("\"activity_date\":\"").append(rs.getTimestamp("activity_date")).append("\"")
                    .append("}");
                first = false;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return json.append("]").toString();
    }
}