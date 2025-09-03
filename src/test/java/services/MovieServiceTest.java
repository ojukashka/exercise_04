package services;

import exceptions.DatabaseException;
import exceptions.MovieNotFoundException;
import models.Movie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repositories.MovieRepository;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovieServiceTest {

    @Mock
    private MovieRepository movieRepository;

    @InjectMocks
    private MovieService movieService;

    private Movie testMovie;

    @BeforeEach
    void setUp() {
        testMovie = new Movie("Inception", "Sci-Fi", 2010);
    }

    @Test
    void testGetAllMovies_shouldReturnMovieList() {
        // Given: Konfiguriere den Mock
        when(movieRepository.findAll()).thenReturn(Collections.singletonList(testMovie));

        // When: Rufe die Service-Methode auf
        List<Movie> movies = movieService.getAllMovies();

        // Then: Überprüfe das Ergebnis
        assertNotNull(movies);
        assertEquals(1, movies.size());
        assertEquals("Inception", movies.get(0).getTitle());
        verify(movieRepository, times(1)).findAll(); // Überprüfe, ob die Repo-Methode aufgerufen wurde
    }

    @Test
    void testAddMovie_shouldCallRepositoryAdd() {
        // When
        movieService.addMovie(testMovie);

        // Then
        verify(movieRepository, times(1)).add(testMovie);
    }

    @Test
    void testDeleteMovie_whenRepositoryThrowsNotFound_shouldPropagateException() {
        // Given: Simuliere, dass das Repository eine Exception wirft
        doThrow(new MovieNotFoundException("Not found")).when(movieRepository).delete(any(Movie.class));

        // When & Then: Überprüfe, ob der Service die Exception korrekt weiterleitet
        assertThrows(MovieNotFoundException.class, () -> {
            movieService.deleteMovie(testMovie);
        });
    }

    @Test
    void testUpdateMovie_whenRepositoryThrowsDatabaseException_shouldPropagateException() {
        // Given
        doThrow(new DatabaseException("DB error", null)).when(movieRepository).update(any(Movie.class));

        // When & Then
        assertThrows(DatabaseException.class, () -> {
            movieService.updateMovie(testMovie);
        });
    }
}