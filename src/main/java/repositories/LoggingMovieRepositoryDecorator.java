package repositories;

import models.Movie;
import java.util.List;

public class LoggingMovieRepositoryDecorator implements IMovieRepository {
    private final IMovieRepository wrappedRepository;

    public LoggingMovieRepositoryDecorator(IMovieRepository wrappedRepository) {
        this.wrappedRepository = wrappedRepository;
    }

    @Override
    public List<Movie> findAll() {
        System.out.println("LOG: Attempting to find all movies...");
        List<Movie> result = wrappedRepository.findAll();
        System.out.println("LOG: Found " + result.size() + " movies.");
        return result;
    }

    @Override
    public void add(Movie movie) {
        System.out.println("LOG: Attempting to add movie: " + movie.getTitle());
        wrappedRepository.add(movie);
        System.out.println("LOG: Movie added successfully.");
    }

    @Override
    public void update(Movie movie) {
        System.out.println("LOG: Attempting to update movie with ID: " + movie.getId());
        wrappedRepository.update(movie);
        System.out.println("LOG: Movie updated successfully.");
    }

    @Override
    public void delete(Movie movie) {
        System.out.println("LOG: Attempting to delete movie: " + movie.getTitle());
        wrappedRepository.delete(movie);
        System.out.println("LOG: Movie deleted successfully.");
    }
}