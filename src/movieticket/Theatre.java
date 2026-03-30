package movieticket;

import java.util.ArrayList;
import java.util.List;

public class Theatre {
    private final TheatreDetails theatreDetails;
    private final List<Screen> screens;
    private final List<Show> shows;

    public Theatre(TheatreDetails theatreDetails) {
        this.theatreDetails = theatreDetails;
        this.screens = new ArrayList<>();
        this.shows = new ArrayList<>();
    }

    public TheatreDetails getTheatreDetails() {
        return theatreDetails;
    }

    public List<Screen> getScreens() {
        return screens;
    }

    public List<Show> getShows() {
        return shows;
    }

    public void addScreen(Screen screen) {
        screens.add(screen);
    }

    public void addShow(Show show) {
        shows.add(show);
    }

    public List<Show> getShowsGivenMovie(Movie movie) {
        List<Show> result = new ArrayList<>();
        for (Show show : shows) {
            if (show.getMovie().getMovieId().equals(movie.getMovieId())) {
                result.add(show);
            }
        }
        return result;
    }
}
