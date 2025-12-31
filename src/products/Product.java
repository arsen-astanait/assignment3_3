package products;
import suppliers.Supplier;

public class Product {
    private int id;
    private String name;
    private double price;
    private Supplier supplier;

    public Product(int id, String name, double price, Supplier supplier) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.supplier = supplier;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public Supplier getSupplier() {
        return supplier;
    }


    public void setName(String name){
        this.name = name;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public void DisplayProduct(){
        System.out.println("Product ID: " + "\nProduct Name: " + name + "\nProduct Price: " + price + "\nProduct Supplier: " + supplier.getName());
    }
}
