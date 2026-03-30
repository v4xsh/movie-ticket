package movieticket;

import java.util.List;
import java.util.UUID;

public class AdminAPI {
    private final MovieTicketBookingSystem system;

    public AdminAPI(MovieTicketBookingSystem system) {
        this.system = system;
    }

    public Movie addMovie(User user, String cityName, MovieDetails movieDetails) {
        if (user.getUserType() != UserType.ADMIN) {
            System.out.println("Only admin can add movie.");
            return null;
        }
        City city = system.getCities().get(cityName);
        if (city == null) {
            System.out.println("City not found: " + cityName);
            return null;
        }

        Movie movie = new Movie("MOV-" + UUID.randomUUID().toString().substring(0, 8), movieDetails);
        city.addMovie(movie);
        System.out.println("Movie added: " + movieDetails.getName());
        return movie;
    }

    public Theatre addTheatre(User user, String cityName, TheatreDetails theatreDetails) {
        if (user.getUserType() != UserType.ADMIN) {
            System.out.println("Only admin can add theatre.");
            return null;
        }
        City city = system.getCities().get(cityName);
        if (city == null) {
            System.out.println("City not found: " + cityName);
            return null;
        }

        Theatre theatre = new Theatre(theatreDetails);
        city.addTheatre(theatre);
        System.out.println("Theatre added: " + theatreDetails.getName());
        return theatre;
    }

    public Screen addScreen(User user, Theatre theatre, ScreenType screenType, int basePrice) {
        if (user.getUserType() != UserType.ADMIN) {
            System.out.println("Only admin can add screen.");
            return null;
        }
        Screen screen = new Screen("SCR-" + UUID.randomUUID().toString().substring(0, 6), screenType, basePrice);
        theatre.addScreen(screen);
        System.out.println("Screen added: " + screen.getScreenId());
        return screen;
    }

    public Show addShow(User user, Theatre theatre, Movie movie, Timings timings, Screen screen, List<Seat> seats) {
        if (user.getUserType() != UserType.ADMIN) {
            System.out.println("Only admin can add show.");
            return null;
        }

        Show show = new Show("SHOW-" + UUID.randomUUID().toString().substring(0, 8), theatre, movie, timings, screen,
                seats, new BasicPricingStrategy());
        theatre.addShow(show);
        movie.addShow(show);
        movie.addTheatre(theatre);
        System.out.println("Show added: " + show.getShowId());
        return show;
    }
}
