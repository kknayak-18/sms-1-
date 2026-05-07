
package dao;
import db.DBConnection;
import models.*;
import java.sql.*;

public class UserDAO {
    public User login(String email, String password) {
        String sql = "SELECT * FROM users WHERE email=? AND password=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int    id   = rs.getInt("id");
                String name = rs.getString("name");
                String role = rs.getString("role");
                if      (role.equals("ADMIN"))    return new Admin(id, name, email);
                else if (role.equals("OPERATOR")) return new Operator(id, name, email);
                else                              return new EndUser(id, name, email);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
    public String getAllUsers() {
        StringBuilder json = new StringBuilder("[");
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT id,name,email,role FROM users")) {
            boolean first = true;
            while (rs.next()) {
                if (!first) json.append(",");
                json.append("{\"id\":").append(rs.getInt("id"))
                    .append(",\"name\":\"").append(rs.getString("name"))
                    .append("\",\"email\":\"").append(rs.getString("email"))
                    .append("\",\"role\":\"").append(rs.getString("role"))
                    .append("\"}");
                first = false;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return json.append("]").toString();
    }
}