package dao;
import db.DBConnection;
import java.sql.*;

public class RecordDAO {

    public String getAll() {
        StringBuilder json = new StringBuilder("[");
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM records")) {
            boolean first = true;
            while (rs.next()) {
                if (!first) json.append(",");
                json.append("{\"id\":").append(rs.getInt("id"))
                    .append(",\"title\":\"").append(rs.getString("title"))
                    .append("\",\"description\":\"").append(rs.getString("description"))
                    .append("\"}");
                first = false;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return json.append("]").toString();
    }

    public void add(String title, String desc) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO records(title,description) VALUES(?,?)")) {
            ps.setString(1, title);
            ps.setString(2, desc);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void update(int id, String title, String desc) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "UPDATE records SET title=?,description=? WHERE id=?")) {
            ps.setString(1, title);
            ps.setString(2, desc);
            ps.setInt(3, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "DELETE FROM records WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
