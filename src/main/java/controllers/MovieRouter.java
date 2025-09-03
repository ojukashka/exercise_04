package controllers;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import controllers.routing.RouteHandler;
import utils.HttpUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class MovieRouter implements HttpHandler {
    private final List<RouteHandler> handlers;
    private final GlobalExceptionHandler exceptionHandler;

    public MovieRouter(List<RouteHandler> handlers, GlobalExceptionHandler exceptionHandler) {
        this.handlers = handlers;
        this.exceptionHandler = exceptionHandler;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try {
            String method = exchange.getRequestMethod();
            // Trim trailing slashes for better matching
            String path = exchange.getRequestURI().getPath().replaceAll("/$", "");

            Optional<RouteHandler> handler = handlers.stream()
                    .filter(h -> h.canHandle(method, path))
                    .findFirst();

            if (handler.isPresent()) {
                handler.get().handle(exchange);
            } else {
                HttpUtils.sendErrorResponse(exchange, 404, "Endpoint not found");
            }
        } catch (Throwable e) {
            exceptionHandler.handle(e, exchange);
        }
    }
}