package movieticket;

import java.util.Map;
import java.util.UUID;

public class PaymentAPI {
    private final PaymentGateway paymentGateway;

    public PaymentAPI(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public PaymentInfo makePayment(Booking booking, Show show, String paymentType, Receipt receipt) {
        if (booking == null || booking.getStatus() != BookingStatus.PAYMENT_PENDING) {
            System.out.println("Payment failed. Booking is invalid.");
            return null;
        }

        Map<Seat, Integer> allPrices = show.getPricingStrategy().calculatePrices(show);
        double subtotal = 0;
        for (Seat seat : booking.getSeats()) {
            Integer seatPrice = allPrices.get(seat);
            if (seatPrice != null) {
                subtotal += seatPrice;
            }
        }

        double total = receipt.getTotalGivenSeatPrice(subtotal);
        PaymentInfo paymentInfo = new PaymentInfo(total, paymentType, "PAY-" + UUID.randomUUID().toString().substring(0, 8));

        boolean success = paymentGateway.pay(paymentInfo);
        if (!success) {
            System.out.println("Payment failed at gateway.");
            return null;
        }

        booking.updateBookingStatus(BookingStatus.CONFIRMED);
        for (Seat seat : booking.getSeats()) {
            seat.setSeatState(SeatState.OCCUPIED);
        }

        System.out.println("Payment successful. Amount paid: " + total);
        return paymentInfo;
    }

    public Ticket generateTicket(Booking booking, Show show, PaymentInfo paymentInfo) {
        if (booking == null || paymentInfo == null || booking.getStatus() != BookingStatus.CONFIRMED) {
            System.out.println("Ticket generation failed.");
            return null;
        }

        String showDetails = show.getTimings() + " | Screen " + show.getScreen().getScreenId() + " (" + show.getScreen().getScreenType() + ")";
        String ticketId = "TKT-" + UUID.randomUUID().toString().substring(0, 8);
        return new Ticket(ticketId, show.getMovie().getMovieDetails(), show.getTheatre().getTheatreDetails(), showDetails,
                paymentInfo);
    }
}
