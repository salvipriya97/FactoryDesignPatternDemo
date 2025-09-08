package with.factory.design.pattern;

public class Order {

   public void pay(String paymentMode, double amount) {
       PaymentProcessorFactory.getPaymentProcessor(paymentMode).pay(amount);
   }

   /*
   * Here using the factory design pattern, you can add as many new payment methods
   * without modifying the client code, only the factory class
   *
   * */
}
