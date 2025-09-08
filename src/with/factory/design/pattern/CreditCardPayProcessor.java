package with.factory.design.pattern;

public class CreditCardPayProcessor implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using credit card");
    }
}
