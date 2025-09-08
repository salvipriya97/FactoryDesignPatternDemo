package without.factory.design.pattern;

public class CreditCardPayProcessorWithoutFactoryPatternWithoutFactoryPattern implements PaymentProcessorWithoutFactoryPattern {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using credit card");
    }
}
