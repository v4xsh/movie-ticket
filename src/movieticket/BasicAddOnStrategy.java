package movieticket;

public class BasicAddOnStrategy implements IAddOnPriceStrategy {
    private final double taxPercent;
    private final double convenienceFee;

    public BasicAddOnStrategy(double taxPercent, double convenienceFee) {
        this.taxPercent = taxPercent;
        this.convenienceFee = convenienceFee;
    }

    @Override
    public double calcExtraCosts(double price) {
        double tax = (price * taxPercent) / 100.0;
        return price + tax + convenienceFee;
    }
}
