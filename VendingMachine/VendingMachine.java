import Order.DespenseState;
import Order.OrderContext;
import Order.PaymentState;
import Order.SelectProductState;

public class VendingMachine {
    public static void main(String[] args) {
        OrderContext order = OrderContext.getOrderContext(101);
        boolean transactionCompleted = false;
        try {
            boolean res = order.getCurrentState().next(order);
            if (res) {
                order.setState(new SelectProductState());
                res = order.getCurrentState().next(order);
            }

            if (res) {
                order.setState(new PaymentState());
                res = order.getCurrentState().next(order);
            }

            if (res) {
                order.setState(new DespenseState());
                res = order.getCurrentState().next(order);
            }
            transactionCompleted = res;
        } catch (Exception exception) {
            System.out.println("Transaction aborted due to an error: " + exception.getMessage());
        } finally {
            if (order.getCart() != null) {
                if (transactionCompleted) {
                    order.getCart().clear();
                } else {
                    order.getCart().dismantle(order.getInventory());
                }
            }
        }
    }
}
