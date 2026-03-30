package movieticket;

public class Seat {
    private final String seatId;
    private SeatState seatState;
    private final SeatType seatType;
    private final int basePrice;

    public Seat(String seatId, SeatType seatType, int basePrice) {
        this.seatId = seatId;
        this.seatType = seatType;
        this.basePrice = basePrice;
        this.seatState = SeatState.FREE;
    }

    public String getSeatId() {
        return seatId;
    }

    public SeatState getSeatState() {
        return seatState;
    }

    public void setSeatState(SeatState seatState) {
        this.seatState = seatState;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public int getBasePrice() {
        return basePrice;
    }
}
