package movieticket;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SearchAPI {
    private final MovieTicketBookingSystem system;

    public SearchAPI(MovieTicketBookingSystem system) {
        this.system = system;
    }

    public List<String> getCities() {
        return new ArrayList<>(system.getCities().keySet());
    }

    public List<Theatre> getTheatres(String cityName) {
        City city = system.getCities().get(cityName);
        if (city == null) {
            return new ArrayList<>();
        }
        return city.getTheatres();
    }

    public List<Movie> getMovies(String cityName) {
        City city = system.getCities().get(cityName);
        if (city == null) {
            return new ArrayList<>();
        }
        return city.getMovies();
    }

    public List<Show> getShowsForMovie(Movie movie) {
        return movie.getShows();
    }

    public List<Show> getShowsForMovie(String cityName, String movieName) {
        List<Show> result = new ArrayList<>();
        City city = system.getCities().get(cityName);
        if (city == null) {
            return result;
        }
        for (Movie movie : city.getMovies()) {
            if (movie.getMovieDetails().getName().equalsIgnoreCase(movieName)) {
                result.addAll(movie.getShows());
            }
        }
        return result;
    }

    public Map<Seat, Integer> getSeatPricesForShow(Show show) {
        return show.getPricingStrategy().calculatePrices(show);
    }

    public Map<String, Seat> getSeatsForShow(Show show) {
        return show.getSeats();
    }
}
