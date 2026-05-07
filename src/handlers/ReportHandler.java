package handlers;
import com.sun.net.httpserver.*;
import dao.ReportDAO;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class ReportHandler implements HttpHandler {
    ReportDAO repDAO = new ReportDAO();

    public void handle(HttpExchange ex) throws IOException {
        ex.getResponseHeaders().add("Access-Control-Allow-Origin",  "*");
        ex.getResponseHeaders().add("Access-Control-Allow-Methods", "GET,POST,OPTIONS");
        ex.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
        ex.getResponseHeaders().add("Content-Type", "application/json");

        if ("OPTIONS".equals(ex.getRequestMethod())) {
            ex.sendResponseHeaders(204, -1); return;
        }

        String method = ex.getRequestMethod();
        String res    = "{}";

        if ("GET".equals(method)) {
            res = repDAO.getAll();

        } else if ("POST".equals(method)) {
            String body    = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            String title   = getValue(body, "title");
            String by      = getValue(body, "by");
            String summary = getValue(body, "summary");
            repDAO.save(title, by, summary);
            res = "{\"message\":\"Report saved\"}";
        }

        byte[] b = res.getBytes(StandardCharsets.UTF_8);
        ex.sendResponseHeaders(200, b.length);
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