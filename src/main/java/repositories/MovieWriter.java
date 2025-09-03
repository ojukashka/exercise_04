package repositories;

import models.Movie;

public interface MovieWriter {
    void add(Movie movie);
    void update(Movie movie);
    void delete(Movie movie);
}