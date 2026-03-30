package movieticket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class BookingAPI {
    private final Map<String, Booking> bookings;

    public BookingAPI() {
        this.bookings = new HashMap<>();
    }

    public List<Seat> selectSeats(Show show, List<String> seatIds) {
        List<Seat> selectedSeats = new ArrayList<>();
        for (String seatId : seatIds) {
            Seat seat = show.getSeats().get(seatId);
            if (seat == null) {
                System.out.println("Seat does not exist: " + seatId);
                continue;
            }
            if (seat.getSeatState() != SeatState.FREE) {
                System.out.println("Seat not available: " + seatId);
                continue;
            }
            seat.setSeatState(SeatState.SELECTED);
            selectedSeats.add(seat);
            System.out.println("Seat selected: " + seatId);
        }
        return selectedSeats;
    }

    public Booking bookTickets(String userId, Show show, List<String> seatIds) {
        List<Seat> finalSeats = new ArrayList<>();
        for (String seatId : seatIds) {
            Seat seat = show.getSeats().get(seatId);
            if (seat == null || (seat.getSeatState() != SeatState.FREE && seat.getSeatState() != SeatState.SELECTED)) {
                System.out.println("Booking failed. Invalid/unavailable seat: " + seatId);
                return null;
            }
            finalSeats.add(seat);
        }

        for (Seat seat : finalSeats) {
            seat.setSeatState(SeatState.PAYMENT_PENDING);
        }

        String bookingId = "BKG-" + UUID.randomUUID().toString().substring(0, 8);
        Booking booking = new Booking(bookingId, userId, show.getShowId(), finalSeats, BookingStatus.PAYMENT_PENDING);
        bookings.put(bookingId, booking);
        System.out.println("Booking created. Booking ID: " + bookingId);
        return booking;
    }

    public boolean cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            System.out.println("Booking not found: " + bookingId);
            return false;
        }
        booking.cancelBooking();
        for (Seat seat : booking.getSeats()) {
            seat.setSeatState(SeatState.FREE);
        }
        System.out.println("Booking cancelled: " + bookingId);
        return true;
    }

    public Booking getBooking(String bookingId) {
        return bookings.get(bookingId);
    }
}
