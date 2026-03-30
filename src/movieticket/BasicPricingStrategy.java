package movieticket;

import java.util.HashMap;
import java.util.Map;

public class BasicPricingStrategy implements IPricingStrategy {

    @Override
    public Map<Seat, Integer> calculatePrices(Show show) {
        Map<Seat, Integer> prices = new HashMap<>();
        for (Seat seat : show.getSeats().values()) {
            int multiplier = 1;
            if (seat.getSeatType() == SeatType.GOLD) {
                multiplier = 2;
            } else if (seat.getSeatType() == SeatType.RECLINER) {
                multiplier = 3;
            }
            int finalPrice = (seat.getBasePrice() * multiplier) + show.getScreen().getBasePrice();
            prices.put(seat, finalPrice);
        }
        return prices;
    }
}
