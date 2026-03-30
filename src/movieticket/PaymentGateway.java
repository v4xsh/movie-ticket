package movieticket;

public class PaymentGateway {
    public boolean pay(PaymentInfo paymentInfo) {
        System.out.println("Payment gateway processing payment: " + paymentInfo.getPaymentId());
        return true;
    }
}
