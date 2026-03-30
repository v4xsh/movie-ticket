package movieticket;

import java.util.Map;

public interface IPricingStrategy {
    Map<Seat, Integer> calculatePrices(Show show);
}
