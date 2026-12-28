package Payment;

public class CardPayment implements PaymentStrategy {
    private String cardNumber;
    private String cvv;

    public CardPayment(String cardNumber, String cvv) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Card ending in " + cardNumber.substring(cardNumber.length() - 4));
        return true;
    }
}