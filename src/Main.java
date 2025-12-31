import Inventory.Inventory;
import products.Product;
import suppliers.Supplier;

public class Main {
    public static void main(String[] args) {

        Supplier supplier1 = new Supplier(1, "Coca Cola Co.", "cocacola@gmail.com");
        Supplier supplier2 = new Supplier(13, "Rodina", "rodina@gmail.com");

        Product product1 = new Product(101, "Coca Cola 1l", 600.0, supplier1);
        Product product2 = new Product(102, "Milk Rodina 0,5l", 400.0, supplier2);

        Inventory inventory1 = new Inventory(product1, 234);
        Inventory inventory2 = new Inventory(product2, 155);


        System.out.println("Inventory 1:\n");
        inventory1.DisplayInventory();

        System.out.println("\n\nInventory 2:\n");
        inventory2.DisplayInventory();


        System.out.println("\nComparison:");
        if (inventory1.calculateTotalValue() > inventory2.calculateTotalValue()) {
            System.out.println("Inventory 1 has higher total value");
        } else {
            System.out.println("Inventory 2 has higher total value");
        }
    }
}