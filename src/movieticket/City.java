package movieticket;

import java.util.ArrayList;
import java.util.List;

public class City {
    private final String cityName;
    private final List<Movie> movies;
    private final List<Theatre> theatres;

    public City(String cityName) {
        this.cityName = cityName;
        this.movies = new ArrayList<>();
        this.theatres = new ArrayList<>();
    }

    public String getCityName() {
        return cityName;
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public List<Theatre> getTheatres() {
        return theatres;
    }

    public void addMovie(Movie movie) {
        if (!movies.contains(movie)) {
            movies.add(movie);
        }
    }

    public void addTheatre(Theatre theatre) {
        if (!theatres.contains(theatre)) {
            theatres.add(theatre);
        }
    }
}
