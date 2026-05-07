package handlers;
import com.sun.net.httpserver.*;
import dao.UserDAO;
import models.User;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class LoginHandler implements HttpHandler {
    UserDAO userDAO = new UserDAO();

    public void handle(HttpExchange ex) throws IOException {
        addCORS(ex);
        if ("OPTIONS".equals(ex.getRequestMethod())) {
            ex.sendResponseHeaders(204, -1); return;
        }
        String body  = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        String email = getValue(body, "email");
        String pass  = getValue(body, "password");
        User user    = userDAO.login(email, pass);

        String res; int code;
        if (user != null) { res = user.toJson(); code = 200; }
        else { res = "{\"error\":\"Wrong email or password\"}"; code = 401; }
        send(ex, code, res);
    }

    void addCORS(HttpExchange ex) {
        ex.getResponseHeaders().add("Access-Control-Allow-Origin",  "*");
        ex.getResponseHeaders().add("Access-Control-Allow-Methods", "POST,OPTIONS");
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
