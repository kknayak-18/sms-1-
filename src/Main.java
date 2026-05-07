import com.sun.net.httpserver.HttpServer;
import handlers.*;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/login",    new LoginHandler());
        server.createContext("/api/records",  new RecordHandler());
        server.createContext("/api/activity", new ActivityHandler());
        server.createContext("/api/reports",  new ReportHandler());
        server.createContext("/api/users",    new UserHandler()); // ← THIS LINE

        server.setExecutor(null);
        server.start();
        System.out.println("✅ Server running at http://localhost:8080");
    }
}