package app;

import com.sun.net.httpserver.HttpServer;
import utils.DatabaseUtil;
import java.io.IOException;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        DatabaseUtil.initDatabase();

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Die Main-Klasse hängt nur noch von der Fabrik ab
        server.createContext("/api/movies", DependencyFactory.createMovieRouter());

        server.setExecutor(null);
        System.out.println("HTTP server started on http://localhost:8080");
        server.start();
    }
}