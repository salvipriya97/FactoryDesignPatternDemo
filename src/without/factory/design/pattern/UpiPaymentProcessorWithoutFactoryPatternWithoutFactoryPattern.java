package without.factory.design.pattern;

public class UpiPaymentProcessorWithoutFactoryPatternWithoutFactoryPattern implements PaymentProcessorWithoutFactoryPattern {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}
