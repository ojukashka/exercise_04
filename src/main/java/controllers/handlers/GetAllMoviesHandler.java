package controllers.handlers;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import controllers.routing.RouteHandler;
import services.MovieService;
import utils.HttpUtils;
import java.io.IOException;

public class GetAllMoviesHandler implements RouteHandler {
    private final MovieService movieService;
    private final Gson gson = new Gson();

    public GetAllMoviesHandler(MovieService movieService) {
        this.movieService = movieService;
    }

    @Override
    public boolean canHandle(String method, String path) {
        return method.equalsIgnoreCase("GET") && path.equals("/api/movies/getAll");
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String jsonResponse = gson.toJson(movieService.getAllMovies());
        HttpUtils.sendResponse(exchange, 200, jsonResponse);
    }
}