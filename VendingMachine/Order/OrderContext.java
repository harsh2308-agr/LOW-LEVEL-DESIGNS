package Order;

import Machine.Cart;
import Machine.Inventory;
import Machine.User;
import java.util.Scanner;

public class OrderContext {
    private static OrderContext orderContext;
    private static OrderState currentState;
    private static Inventory inventory;
    private static Cart cart;
    private static final Scanner input = new Scanner(System.in);

    private static User user;

    private OrderContext(){};
    public static OrderContext getOrderContext(int userId) {
        if(orderContext==null) {
            orderContext = new OrderContext();
            orderContext.user = User.getUser(userId);
            orderContext.currentState = new NewState();
            orderContext.inventory = Inventory.getInstance();
            orderContext.cart = null;
        }
        return orderContext;
    }

    public void setState(OrderState state) {
        this.currentState = state;
    }

    public void nextStep() {
        currentState.next(this);
    }

    public void cancelOrder() {
        currentState.cancel(this);
    }

    public void printStatus() {
        System.out.println(currentState.getStatus());
    }

    public OrderContext getOrderContext() {
        return orderContext;
    }

    public void setOrderContext(OrderContext orderContext) {
        this.orderContext = orderContext;
    }

    public OrderState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(OrderState currentState) {
        this.currentState = currentState;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public User getUser() {
        return user;
    }

    public Scanner getInput() {
        return input;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
