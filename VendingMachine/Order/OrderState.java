package Order;

public interface OrderState {
    boolean next(OrderContext order);
    void cancel(OrderContext order);
    String getStatus();
}
