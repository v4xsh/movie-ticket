package movieticket;

public class Receipt {
    private final String receiptId;
    private final IAddOnPriceStrategy addOnPriceStrategy;

    public Receipt(String receiptId, IAddOnPriceStrategy addOnPriceStrategy) {
        this.receiptId = receiptId;
        this.addOnPriceStrategy = addOnPriceStrategy;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public double getTotalGivenSeatPrice(double price) {
        return addOnPriceStrategy.calcExtraCosts(price);
    }
}
