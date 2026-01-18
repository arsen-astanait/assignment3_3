package Inventory;
import products.Product;

public class Inventory {
    private Product product;
    private int count;
    public Inventory(Product product, int count) {
        this.product = product;
        this.count = count;
    }


    public Product getProduct(){
        return product;
    }
    public int getCount(){
        return count;
    }

    public double calculateTotalValue() {
        return product.getPrice() * count;
    }
    @Override
    public String toString(){
        return product.getName() + " | count: " + count + " | total: " + calculateTotalValue();
    }
}
