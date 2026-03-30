package movieticket;

import java.util.List;

public class Booking {
    private BookingStatus status;
    private final String bookingId;
    private final String userId;
    private final String showId;
    private final List<Seat> seats;

    public Booking(String bookingId, String userId, String showId, List<Seat> seats, BookingStatus status) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.showId = showId;
        this.seats = seats;
        this.status = status;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getUserId() {
        return userId;
    }

    public String getShowId() {
        return showId;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public boolean cancelBooking() {
        this.status = BookingStatus.CANCELLED;
        return true;
    }

    public boolean updateBookingStatus(BookingStatus newStatus) {
        this.status = newStatus;
        return true;
    }
}
