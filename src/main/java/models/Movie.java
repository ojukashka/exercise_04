package models;

import java.util.UUID;

public class Movie {
    private UUID id;
    private String title;
    private String genre;
    private int releaseYear;

    // Privater Konstruktor, um die Erstellung nur über den Builder zu erzwingen
    private Movie(Builder builder) {
        this.id = (builder.id == null) ? UUID.randomUUID() : builder.id;
        this.title = builder.title;
        this.genre = builder.genre;
        this.releaseYear = builder.releaseYear;
    }

    // Leerer Konstruktor für GSON und das Repository Mapping
    public Movie() {}

    // Getters
    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getReleaseYear() { return releaseYear; }

    // Setters
    public void setId(UUID id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    // Statische Builder-Klasse
    public static class Builder {
        private UUID id;
        private String title;
        private String genre;
        private int releaseYear;

        public Builder withId(UUID id) {
            this.id = id;
            return this;
        }

        public Builder withTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder withGenre(String genre) {
            this.genre = genre;
            return this;
        }

        public Builder withReleaseYear(int releaseYear) {
            this.releaseYear = releaseYear;
            return this;
        }

        public Movie build() {
            // Hier könnten Validierungen hinzugefügt werden
            if (title == null || genre == null || releaseYear == 0) {
                throw new IllegalStateException("Title, Genre, and Release Year are required.");
            }
            return new Movie(this);
        }
    }
}