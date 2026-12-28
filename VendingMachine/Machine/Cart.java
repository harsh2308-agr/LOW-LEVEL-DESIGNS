package Machine;

import java.util.ArrayList;
import java.util.List;
public class Cart {

    static Cart cart;
    private int userId;
    private double totalPrice;
    private List<Product> items;

    private Cart(int userId) {
        this.userId = userId;
    }

    public void addProduct(Product product) {
        for (Product cartProduct : this.cart.items) {
            if (cartProduct.getId() == product.getId()) {
                cartProduct.setQuantity(cartProduct.getQuantity() + 1);
                this.updateTotalPrice();
                return;
            }
        }
        this.cart.items.add(new Product(product));
        this.updateTotalPrice();
    }

    public void removeProduct(Product product) {
        int index = -1;
        for(int i=0;i<cart.items.size();i++) {
            if(cart.items.get(i).getId()==product.getId()) {
                index = i;
                break;
            }
        }
        if(index!=-1)
            this.cart.items.remove(index);
        this.updateTotalPrice();
    }

    public void dismantle(Inventory inventory) {
        for (Product product : this.cart.items) {
            inventory.restockItem(product, product.getQuantity());
        }
        this.clear();
    }

    public void clear() {
        this.cart.items.clear();
        this.cart.totalPrice = 0;
        cart = null;
    }

    private void updateTotalPrice() {
        double price = 0;
        for(int i=0;i<this.cart.items.size();i++) {
            Product product = this.cart.items.get(i);
            price += product.getPrice() * product.getQuantity();
        }
        this.cart.totalPrice = price;
    }

    public double getPrice() {
        return this.cart.totalPrice;
    }

    public static Cart getInstance(int userId) {
        if(cart==null) {
            cart = new Cart(userId);
            cart.items = new ArrayList<>();
            cart.totalPrice = 0;
        }
        return cart;
    }

    public void viewCart() {
        System.out.println("YOUR CART:----");
        System.out.println("Your total price:- " + this.getPrice());
        for(Product product: items) {
            System.out.println("Product Id:- " + product.getId()+ " Product Name:- " + product.getName() + " price:- "+product.getPrice());
        }
    }
}
