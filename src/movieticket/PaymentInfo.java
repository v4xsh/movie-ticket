package movieticket;

public class PaymentInfo {
    private final double amount;
    private final String type;
    private final String paymentId;

    public PaymentInfo(double amount, String type, String paymentId) {
        this.amount = amount;
        this.type = type;
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public String getPaymentId() {
        return paymentId;
    }
}
