package movieticket;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Show {
    private final String showId;
    private final Theatre theatre;
    private final Movie movie;
    private final Timings timings;
    private final Screen screen;
    private final Map<String, Seat> seats;
    private final IPricingStrategy pricingStrategy;

    public Show(String showId, Theatre theatre, Movie movie, Timings timings, Screen screen, List<Seat> seats,
            IPricingStrategy pricingStrategy) {
        this.showId = showId;
        this.theatre = theatre;
        this.movie = movie;
        this.timings = timings;
        this.screen = screen;
        this.pricingStrategy = pricingStrategy;
        this.seats = new LinkedHashMap<>();
        for (Seat seat : seats) {
            this.seats.put(seat.getSeatId(), seat);
        }
    }

    public String getShowId() {
        return showId;
    }

    public Theatre getTheatre() {
        return theatre;
    }

    public Movie getMovie() {
        return movie;
    }

    public Timings getTimings() {
        return timings;
    }

    public Screen getScreen() {
        return screen;
    }

    public Map<String, Seat> getSeats() {
        return seats;
    }

    public IPricingStrategy getPricingStrategy() {
        return pricingStrategy;
    }

    public boolean changeSeatStatus(Seat seat, SeatState seatState) {
        if (seat == null) {
            return false;
        }
        seat.setSeatState(seatState);
        return true;
    }
}
