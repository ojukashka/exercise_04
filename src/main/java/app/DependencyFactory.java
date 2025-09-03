package app;

import com.sun.net.httpserver.HttpHandler;
import controllers.GlobalExceptionHandler;
import controllers.MovieRouter;
import controllers.handlers.*;
import controllers.routing.RouteHandler;
import repositories.IMovieRepository;
import repositories.JdbcMovieRepository;
import repositories.LoggingMovieRepositoryDecorator;
import services.MovieService;

import java.util.List;

public class DependencyFactory {

    public static HttpHandler createMovieRouter() {
        // 1. Repository-Schicht erstellen
        IMovieRepository baseRepository = new JdbcMovieRepository();
        // Wickel das Basis-Repository in den Decorator
        IMovieRepository decoratedRepository = new LoggingMovieRepositoryDecorator(baseRepository);

        // 2. Service-Schicht erstellen
        MovieService movieService = new MovieService(decoratedRepository);

        // 3. Controller-Schicht (Handler & Router) erstellen
        List<RouteHandler> handlers = List.of(
                new GetAllMoviesHandler(movieService),
                new AddMovieHandler(movieService),
                new UpdateMovieHandler(movieService),
                new DeleteMovieHandler(movieService)
        );

        GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();

        return new MovieRouter(handlers, exceptionHandler);
    }
}