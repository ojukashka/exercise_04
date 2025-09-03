package controllers.routing;

import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;

public interface RouteHandler {
    boolean canHandle(String method, String path);
    void handle(HttpExchange exchange) throws IOException;
}