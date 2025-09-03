package controllers.handlers;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import controllers.routing.RouteHandler;
import models.Movie;
import services.MovieService;
import utils.HttpUtils;
import java.io.IOException;
import java.util.Map;

public class UpdateMovieHandler implements RouteHandler {
    private final MovieService movieService;
    private final Gson gson = new Gson();

    public UpdateMovieHandler(MovieService movieService) {
        this.movieService = movieService;
    }

    @Override
    public boolean canHandle(String method, String path) {
        return method.equalsIgnoreCase("POST") && path.equals("/api/movies/update");
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String requestBody = HttpUtils.readRequestBody(exchange);
        Movie updatedMovieData = gson.fromJson(requestBody, Movie.class);
        movieService.updateMovie(updatedMovieData);
        HttpUtils.sendResponse(exchange, 200, gson.toJson(Map.of("message", "Movie updated successfully")));
    }
}