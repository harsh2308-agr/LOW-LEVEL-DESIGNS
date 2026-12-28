package Machine;

public class Product {
    private int id;
    private int quantity;
    private PRODUCT_TYPE type;
    private String name;

    private double price;

    Product(int id, int quantity, PRODUCT_TYPE type, String name, double price) {
        this.id = id;
        this.quantity = quantity;
        this.type = type;
        this.name = name;
        this.price = price;
    }

    Product(Product other) {
        this.id = other.id;
        this.quantity = 1;
        this.type = other.type;
        this.name = other.name;
        this.price = other.price;
    }

    public int getId() {
        return id;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public PRODUCT_TYPE getType() {
        return type;
    }

    public String getName() {
        return name;
    }
}
