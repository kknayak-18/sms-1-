package dao;
import db.DBConnection;
import java.sql.*;

public class ReportDAO {

    public void save(String title, String by, String summaryData) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO reports(report_title,generated_by,generated_data) VALUES(?,?,?)")) {
            ps.setString(1, title);
            ps.setString(2, by);
            ps.setString(3, summaryData);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public String getAll() {
        StringBuilder json = new StringBuilder("[");
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT * FROM reports ORDER BY created_at DESC")) {
            boolean first = true;
            while (rs.next()) {
                if (!first) json.append(",");
                String data = rs.getString("generated_data");
                if (data == null) data = "";
                data = data.replace("\\", "").replace("\n", " ");
                json.append("{")
                    .append("\"id\":").append(rs.getInt("id")).append(",")
                    .append("\"report_title\":\"").append(rs.getString("report_title")).append("\",")
                    .append("\"generated_by\":\"").append(rs.getString("generated_by")).append("\",")
                    .append("\"generated_data\":\"").append(data).append("\",")
                    .append("\"created_at\":\"").append(rs.getTimestamp("created_at")).append("\"")
                    .append("}");
                first = false;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return json.append("]").toString();
    }
}