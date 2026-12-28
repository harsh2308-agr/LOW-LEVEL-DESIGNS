package Order;

import Machine.Product;

public class SelectProductState implements OrderState {

    @Override
    public boolean next(OrderContext order) {
        java.util.Scanner sc = order.getInput();
        System.out.println("Select the items to buy:- ");
        int productId = -1;
        while(productId!=0 && productId!=100) {
            System.out.println("Enter the id of the product you want to buy ?? or 0 to exit and 100 to checkout");
            if (!sc.hasNextInt()) {
                return false;
            }
            productId = sc.nextInt();
            if (productId == 0 || productId == 100) {
                break;
            }
            boolean res = this.addToCart(productId, order);
            if(!res)
                System.out.println("Error adding item, enter the correct id");
        }
        if(productId==0)
            return false;
        order.getCart().viewCart();
        this.getStatus();
        return true;
    }

    @Override
    public void cancel(OrderContext order) {
        return;
    }

    @Override
    public String getStatus() {
        return "Items Selected:- Proceed to view Cart and Make Payment";
    }

    private boolean addToCart(int productId, OrderContext orderContext) {
        Product product = orderContext.getInventory().findProduct(productId);
        if(product==null)
            return false;
        orderContext.getCart().addProduct(product);
        orderContext.getInventory().removeItem(product);
        return true;
    }
}
