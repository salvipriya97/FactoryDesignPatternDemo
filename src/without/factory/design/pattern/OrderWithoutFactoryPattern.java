package without.factory.design.pattern;

public class OrderWithoutFactoryPattern {

    public void pay(String paymentMode, double amount) {
        if (paymentMode.equals("creditCard")) {
            new CreditCardPayProcessorWithoutFactoryPatternWithoutFactoryPattern().pay(amount);
        } else if (paymentMode.equals("upi")) {
            new UpiPaymentProcessorWithoutFactoryPatternWithoutFactoryPattern().pay(amount);
        } else {
            throw new UnsupportedOperationException("Payment method not supported");
        }
    }

    /*
    * Why this is bad:
      Client code has to know all concrete classes.
      Every time a new payment method is added, client code changes.
      Violates Open/Closed Principle.
    * */
}
