package Machine;

import java.util.*;
public class Inventory {
    private static Inventory inventory;

    private Inventory(){}

    static HashMap<PRODUCT_TYPE, List<Product>> stock;

    public static Inventory getInstance() {
        if(inventory==null) {
            inventory = new Inventory();
            stock = new HashMap<>();
            stock.put(PRODUCT_TYPE.DRINK, new ArrayList<Product>());
            stock.put(PRODUCT_TYPE.SNACKS, new ArrayList<Product>());
            stock.put(PRODUCT_TYPE.CHOCOLATE, new ArrayList<Product>());
            fillInventory();
        }
        return inventory;
    }

    public static void fillInventory() {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, 10, PRODUCT_TYPE.CHOCOLATE, "FIVE STAR", 10));
        products.add(new Product(2, 10, PRODUCT_TYPE.CHOCOLATE, "DAIRY MILK", 50));
        products.add(new Product(3, 10, PRODUCT_TYPE.SNACKS, "KURKURE", 10));
        products.add(new Product(4, 10, PRODUCT_TYPE.SNACKS, "LAYS", 20));
        products.add(new Product(5, 10, PRODUCT_TYPE.DRINK, "MAZA", 25));
        products.add(new Product(6, 10, PRODUCT_TYPE.DRINK, "COCO COLA", 30));
        products.add(new Product(7, 10, PRODUCT_TYPE.DRINK, "DIET COKE", 40));
        products.add(new Product(8, 10, PRODUCT_TYPE.DRINK, "FANTA", 30));

        for(Product product: products){
            addItem(product);
        }
    }

    private static void addItem(Product product) {
        switch (product.getType()) {
            case DRINK:
                List<Product> drinks = stock.get(product.getType());
                Product p = null;
                for(Product product1: drinks) {
                    if(product1.getId() == product.getId()) {
                        p = product1;
                        product1.setQuantity(product1.getQuantity() + product.getQuantity());
                        break;
                    }
                }
                if(p==null) {
                    p = product;
                    drinks.add(p);
                }
                break;
            case SNACKS:
                List<Product> snacks = stock.get(product.getType());
                Product p1 = null;
                for(Product product1: snacks) {
                    if(product1.getId() == product.getId()) {
                        p1 = product1;
                        product1.setQuantity(product1.getQuantity() + product.getQuantity());
                        break;
                    }
                }
                if(p1==null) {
                    p1 = product;
                    snacks.add(p1);
                }
                break;
            case CHOCOLATE:
                List<Product> chocolates = stock.get(product.getType());
                Product p2 = null;
                for(Product product1: chocolates) {
                    if(product1.getId() == product.getId()) {
                        p2 = product1;
                        product1.setQuantity(product1.getQuantity() + product.getQuantity());
                        break;
                    }
                }
                if(p2==null) {
                    p2 = product;
                    chocolates.add(p2);
                }
                break;
            default:
                break;
        }
    }

    public void removeItem(Product product) {
        List<Product> products = this.stock.get(product.getType());
        Product product1 = products.stream()
                .filter(p -> p.getId() == product.getId())
                .findAny()
                .orElse(null);
        int qty = product1.getQuantity()-1;
        int idx = products.indexOf(product1);
        if(qty==0) {
            products.remove(idx);
        } else {
            product1.setQuantity(product1.getQuantity()-1);
            products.set(idx, product1);
        }
    }

    public void restockItem(Product product, int quantity) {
        List<Product> products = stock.get(product.getType());
        Product existingProduct = products.stream()
                .filter(p -> p.getId() == product.getId())
                .findAny()
                .orElse(null);

        if (existingProduct != null) {
            existingProduct.setQuantity(existingProduct.getQuantity() + quantity);
        } else {
            products.add(new Product(product.getId(), quantity, product.getType(),
                    product.getName(), product.getPrice()));
        }
    }

    public void displayInventory() {
        System.out.println("***************DISPLAY Machine.Inventory:---******************");
        Iterator<PRODUCT_TYPE> iterator = this.stock.keySet().iterator();
        while(iterator.hasNext()){
            PRODUCT_TYPE type = iterator.next();
            switch (type) {
                case DRINK:
                    System.out.println("*********---DRINKS----*************");
                    List<Product> products = this.stock.get(type);
                    for(Product product: products) {
                        System.out.println("Machine.Product ID:- "+ product.getId() + " Machine.Product Name:- " + product.getName() + " Price:- " + product.getPrice());
                    }
                    System.out.println();
                    break;
                case SNACKS:
                    System.out.println("*********---SNACKS----*************");
                    List<Product> products1 = this.stock.get(type);
                    for(Product product: products1) {
                        System.out.println("Machine.Product ID:- "+ product.getId() + " Machine.Product Name:- " + product.getName() + " Price:- " + product.getPrice());
                    }
                    System.out.println();
                    break;

                case CHOCOLATE:
                    System.out.println("*********---CHOCOLATES----*************");
                    List<Product> products2 = this.stock.get(type);
                    for(Product product: products2) {
                        System.out.println("Machine.Product ID:- "+ product.getId() + " Machine.Product Name:- " + product.getName() + " Price:- " + product.getPrice());
                    }
                    System.out.println();
                    break;
                default:
                    break;
            }
        }
    }

    public Product findProduct(int id) {
        Iterator<PRODUCT_TYPE> itr = stock.keySet().iterator();
        while(itr.hasNext()){
            PRODUCT_TYPE key = itr.next();
            List<Product> alist = stock.get(key);
            for(Product p: alist){
                if(p.getId()==id){
                    return p;
                }
            }
        }
        return null;
    }

}
