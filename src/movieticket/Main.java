package movieticket;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        MovieTicketBookingSystem system = new MovieTicketBookingSystem();

        City city = new City("Delhi");
        system.addCity(city);

        User admin = new User("U-ADMIN-1", UserType.ADMIN, "admin_vansh");
        User user = new User("U-101", UserType.USER, "vansh");
        admin.login();
        user.login();

        AdminAPI adminAPI = new AdminAPI(system);
        SearchAPI searchAPI = new SearchAPI(system);
        BookingAPI bookingAPI = new BookingAPI();
        PaymentAPI paymentAPI = new PaymentAPI(new PaymentGateway());

        Movie movie = adminAPI.addMovie(admin, "Delhi",
                new MovieDetails("Interstellar", "U/A", "Space science fiction", "English", "2h 49m"));

        Theatre theatre = adminAPI.addTheatre(admin, "Delhi",
                new TheatreDetails("PVR Saket", "Saket, New Delhi", "Comfort seating"));

        Screen screen = adminAPI.addScreen(admin, theatre, ScreenType.IMAX, 120);

        List<Seat> seatList = new ArrayList<>();
        // Simple seat layout for demo
        seatList.add(new Seat("A1", SeatType.SILVER, 150));
        seatList.add(new Seat("A2", SeatType.SILVER, 150));
        seatList.add(new Seat("A3", SeatType.GOLD, 220));
        seatList.add(new Seat("A4", SeatType.RECLINER, 300));

        Show show = adminAPI.addShow(admin, theatre, movie, new Timings("10:00 AM", "12:50 PM"), screen, seatList);
        if (show == null) {
            System.out.println("Show creation failed. Exiting.");
            return;
        }

        System.out.println("\n=== STEP 1: Search Movie ===");
        List<Show> shows = searchAPI.getShowsForMovie("Delhi", "Interstellar");
        for (Show s : shows) {
            System.out.println("Show Found -> " + s.getShowId() + " at " + s.getTheatre().getTheatreDetails().getName() + " | " + s.getTimings());
        }

        if (shows.isEmpty()) {
            System.out.println("No shows found. Exiting.");
            return;
        }

        Show selectedShow = shows.get(0);
        System.out.println("\n=== STEP 2: Select Show ===");
        System.out.println("Selected show: " + selectedShow.getShowId());

        System.out.println("\nAvailable seat prices:");
        Map<Seat, Integer> seatPriceMap = searchAPI.getSeatPricesForShow(selectedShow);
        for (Seat seat : selectedShow.getSeats().values()) {
            System.out.println(seat.getSeatId() + " (" + seat.getSeatType() + ") -> Rs." + seatPriceMap.get(seat)
                    + " | State: " + seat.getSeatState());
        }

        System.out.println("\n=== STEP 3: Select Seats ===");
        // User picks seats by seat IDs
        List<String> seatIds = Arrays.asList("A1", "A3");
        bookingAPI.selectSeats(selectedShow, seatIds);

        System.out.println("\n=== STEP 4: Book Ticket ===");
        Booking booking = bookingAPI.bookTickets(user.getUserId(), selectedShow, seatIds);
        if (booking == null) {
            System.out.println("Booking failed. Exiting.");
            return;
        }

        System.out.println("\n=== STEP 5: Make Payment ===");
        // Basic add-on strategy: tax + convenience fee
        Receipt receipt = new Receipt("RCPT-001", new BasicAddOnStrategy(18.0, 30.0));
        PaymentInfo paymentInfo = paymentAPI.makePayment(booking, selectedShow, "UPI", receipt);
        if (paymentInfo == null) {
            System.out.println("Payment failed. Exiting.");
            return;
        }

        Ticket ticket = paymentAPI.generateTicket(booking, selectedShow, paymentInfo);
        if (ticket != null) {
            System.out.println("\n=== TICKET GENERATED ===");
            ticket.printTicket();
        }

        System.out.println("\nFlow complete: search -> show select -> seats -> booking -> payment -> ticket");
    }
}
