package with.factory.design.pattern;

public class PaymentProcessorFactory {
    public static PaymentProcessor getPaymentProcessor(String paymentMode) {
        return switch (paymentMode) {
            case "upi" -> new UpiPaymentProcessor();
            case "creditCard" -> new CreditCardPayProcessor();
            default -> throw new UnsupportedOperationException("Payment option not supported");
        };
    }
}
