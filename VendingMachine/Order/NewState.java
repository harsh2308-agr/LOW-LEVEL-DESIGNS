package Order;

import Machine.Cart;

public class NewState implements OrderState {

    @Override
    public boolean next(OrderContext order) {
        order.setCart(Cart.getInstance(order.getUser().getUserId()));
        order.getInventory().displayInventory();
        this.getStatus();
        return true;
    }

    @Override
    public void cancel(OrderContext order) {
        return;
    }

    @Override
    public String getStatus() {
        return "Welcome:- Proceeding to select a fresh Order";
    }
}
