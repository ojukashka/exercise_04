package repositories;

import models.Movie;
import java.util.List;

public interface MovieReader {
    List<Movie> findAll();
}