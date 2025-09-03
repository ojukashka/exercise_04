package repositories;

import exceptions.DatabaseException;
import exceptions.MovieNotFoundException;
import models.Movie;
import utils.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class JdbcMovieRepository implements IMovieRepository {

    @Override
    public List<Movie> findAll() {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM movies";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Movie movie = new Movie();
                movie.setId((UUID) rs.getObject("id"));
                movie.setTitle(rs.getString("title"));
                movie.setGenre(rs.getString("genre"));
                movie.setReleaseYear(rs.getInt("release_year"));
                movies.add(movie);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to retrieve movies from database.", e);
        }
        return movies;
    }

    @Override
    public void add(Movie movie) {
        String sql = "INSERT INTO movies (id, title, genre, release_year) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setObject(1, movie.getId());
            pstmt.setString(2, movie.getTitle());
            pstmt.setString(3, movie.getGenre());
            pstmt.setInt(4, movie.getReleaseYear());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to add movie to database.", e);
        }
    }

    @Override
    public void update(Movie movie) {
        String sql = "UPDATE movies SET title = ?, genre = ?, release_year = ? WHERE id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, movie.getTitle());
            pstmt.setString(2, movie.getGenre());
            pstmt.setInt(3, movie.getReleaseYear());
            pstmt.setObject(4, movie.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new MovieNotFoundException("Movie with ID " + movie.getId() + " not found for update.");
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update movie.", e);
        }
    }

    @Override
    public void delete(Movie movie) {
        String sql = "DELETE FROM movies WHERE title = ? AND genre = ? AND release_year = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, movie.getTitle());
            pstmt.setString(2, movie.getGenre());
            pstmt.setInt(3, movie.getReleaseYear());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new MovieNotFoundException("Movie not found for deletion.");
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete movie.", e);
        }
    }
}