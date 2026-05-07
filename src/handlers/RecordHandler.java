package handlers;
import com.sun.net.httpserver.*;
import dao.ActivityDAO;
import dao.RecordDAO;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class RecordHandler implements HttpHandler {
    RecordDAO   recDAO = new RecordDAO();
    ActivityDAO actDAO = new ActivityDAO();

    public void handle(HttpExchange ex) throws IOException {
        addCORS(ex);
        if ("OPTIONS".equals(ex.getRequestMethod())) {
            ex.sendResponseHeaders(204, -1); return;
        }

        String method = ex.getRequestMethod();
        String path   = ex.getRequestURI().getPath();
        String query  = ex.getRequestURI().getQuery();
        String user   = (query != null && query.startsWith("user=")) ? query.substring(5) : "Unknown";
        String res    = "{}";

        if ("GET".equals(method)) {
            res = recDAO.getAll();

        } else if ("POST".equals(method)) {
            String body  = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            String title = getValue(body, "title");
            String desc  = getValue(body, "description");
            recDAO.add(title, desc);
            actDAO.log(user, "Added record: " + title, "Completed"); // ← status: Completed

        } else if ("PUT".equals(method)) {
            int id       = Integer.parseInt(path.split("/")[3]);
            String body  = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            String title = getValue(body, "title");
            String desc  = getValue(body, "description");
            recDAO.update(id, title, desc);
            actDAO.log(user, "Updated record ID: " + id, "Updated"); // ← status: Updated

        } else if ("DELETE".equals(method)) {
            int id = Integer.parseInt(path.split("/")[3]);
            recDAO.delete(id);
            actDAO.log(user, "Deleted record ID: " + id, "Deleted"); // ← status: Deleted
        }

        send(ex, 200, res.isEmpty() ? "{\"message\":\"Done\"}" : res);
    }

    void addCORS(HttpExchange ex) {
        ex.getResponseHeaders().add("Access-Control-Allow-Origin",  "*");
        ex.getResponseHeaders().add("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
        ex.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
        ex.getResponseHeaders().add("Content-Type", "application/json");
    }

    void send(HttpExchange ex, int code, String body) throws IOException {
        byte[] b = body.getBytes(StandardCharsets.UTF_8);
        ex.sendResponseHeaders(code, b.length);
        ex.getResponseBody().write(b);
        ex.getResponseBody().close();
    }

    String getValue(String json, String key) {
        try {
            String s = "\"" + key + "\":\"";
            int i = json.indexOf(s) + s.length();
            return json.substring(i, json.indexOf("\"", i));
        } catch (Exception e) { return ""; }
    }
}