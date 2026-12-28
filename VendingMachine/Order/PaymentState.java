package Order;

import Payment.CardPayment;
import Payment.PaymentProcessor;
import Payment.UpiPayment;

public class PaymentState implements OrderState {
    PaymentProcessor processor = new PaymentProcessor();
    @Override
    public boolean next(OrderContext order) {
        System.out.println("Please make Payment:- ");
        java.util.Scanner sc = order.getInput();
        int id=-1;
        while(id!=0) {
            System.out.println("Enter 1 for UPI 2 for CC and 0 to exit");
            if (!sc.hasNextInt()) {
                System.out.println("Payment input unavailable.");
                return false;
            }
            id = sc.nextInt();
            switch(id) {
                case 1:
                    System.out.println("enter the upi id");
                    String upiId = sc.next();
                    processor.setPaymentStrategy(new UpiPayment(upiId));
                    return processor.processPayment(order.getCart().getPrice());
                case 2:
                    System.out.println("Enter credit card number");
                    String n = sc.next();
                    System.out.println("Enter the cvv");
                    String cvv = sc.next();
                    processor.setPaymentStrategy(new CardPayment(n, cvv));
                    return processor.processPayment(order.getCart().getPrice());
                default:
                    if (id == 0) {
                        System.out.println("Payment Cancelled!!");
                        return false;
                    }
                    break;
            }

        }
        return false;
    }

    @Override
    public void cancel(OrderContext order) {

    }

    @Override
    public String getStatus() {
        return "check the Tray!!";
    }
}
