package services;

import models.Movie;
import repositories.IMovieRepository;

import java.util.List;

public class MovieService {

    private final IMovieRepository movieRepository;

    public MovieService(IMovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public void addMovie(Movie newMovie) {
        // In einer echten Anwendung gäbe es hier mehr Geschäftslogik
        movieRepository.add(newMovie);
    }

    public void deleteMovie(Movie movieToDelete) {
        movieRepository.delete(movieToDelete);
    }

    public void updateMovie(Movie updatedMovieData) {
        movieRepository.update(updatedMovieData);
    }
}