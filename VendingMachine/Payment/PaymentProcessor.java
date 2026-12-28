package Payment;

public class PaymentProcessor {
    private PaymentStrategy paymentStrategy;

    // Strategy can be set or swapped at runtime
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public boolean processPayment(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment method not selected.");
        }
        return paymentStrategy.pay(amount);
    }
}