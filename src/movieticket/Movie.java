package movieticket;

import java.util.ArrayList;
import java.util.List;

public class Movie {
    private final String movieId;
    private final MovieDetails movieDetails;
    private final List<Theatre> availableTheatres;
    private final List<Show> shows;

    public Movie(String movieId, MovieDetails movieDetails) {
        this.movieId = movieId;
        this.movieDetails = movieDetails;
        this.availableTheatres = new ArrayList<>();
        this.shows = new ArrayList<>();
    }

    public String getMovieId() {
        return movieId;
    }

    public MovieDetails getMovieDetails() {
        return movieDetails;
    }

    public List<Theatre> getAvailableTheatres() {
        return availableTheatres;
    }

    public List<Show> getShows() {
        return shows;
    }

    public void addTheatre(Theatre theatre) {
        if (!availableTheatres.contains(theatre)) {
            availableTheatres.add(theatre);
        }
    }

    public void addShow(Show show) {
        shows.add(show);
    }

    public List<Show> getShowsGivenTheatre(Theatre theatre) {
        List<Show> result = new ArrayList<>();
        for (Show show : shows) {
            if (show.getTheatre().equals(theatre)) {
                result.add(show);
            }
        }
        return result;
    }
}
