package movieticket;

public class Ticket {
    private final String ticketId;
    private final MovieDetails movieDetails;
    private final TheatreDetails theatreDetails;
    private final String showDetails;
    private final PaymentInfo paymentInfo;

    public Ticket(String ticketId, MovieDetails movieDetails, TheatreDetails theatreDetails, String showDetails,
            PaymentInfo paymentInfo) {
        this.ticketId = ticketId;
        this.movieDetails = movieDetails;
        this.theatreDetails = theatreDetails;
        this.showDetails = showDetails;
        this.paymentInfo = paymentInfo;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void printTicket() {
        System.out.println("----- TICKET -----");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Movie: " + movieDetails.getName());
        System.out.println("Theatre: " + theatreDetails.getName());
        System.out.println("Show: " + showDetails);
        System.out.println("Paid: " + paymentInfo.getAmount() + " via " + paymentInfo.getType());
        System.out.println("Payment ID: " + paymentInfo.getPaymentId());
        System.out.println("------------------");
    }
}
