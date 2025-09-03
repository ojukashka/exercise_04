package controllers;

import com.google.gson.JsonSyntaxException;
import com.sun.net.httpserver.HttpExchange;
import exceptions.DatabaseException;
import exceptions.MovieNotFoundException;
import utils.HttpUtils;
import java.io.IOException;

public class GlobalExceptionHandler {
    public void handle(Throwable throwable, HttpExchange exchange) throws IOException {
        if (throwable instanceof MovieNotFoundException) {
            HttpUtils.sendErrorResponse(exchange, 404, throwable.getMessage());
        } else if (throwable instanceof DatabaseException) {
            HttpUtils.sendErrorResponse(exchange, 500, "Internal Server Error");
        } else if (throwable instanceof JsonSyntaxException) {
            HttpUtils.sendErrorResponse(exchange, 400, "Bad Request: Malformed JSON");
        } else {
            throwable.printStackTrace();
            HttpUtils.sendErrorResponse(exchange, 500, "An unexpected error occurred.");
        }
    }
}