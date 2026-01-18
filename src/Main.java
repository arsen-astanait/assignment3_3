import suppliers.Supplier;
import products.Product;
import Inventory.Inventory;

import java.sql.*;

public class Main {
    public static void main(String[] args) {

        try (Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/warehouse_db",
                "postgres",
                "basik228")) {

            Supplier s1 = new Supplier(1, "Coca Cola Co.", "cocacola@gmail.com");
            Supplier s2 = new Supplier(2, "Rodina", "rodina@gmail.com");

            Product p1 = new Product(101, "Coca Cola 1l", 600, s1);
            Product p2 = new Product(102, "Milk Rodina 0.5l", 400, s2);

            Inventory i1 = new Inventory(p1, 234);
            Inventory i2 = new Inventory(p2, 155);

            //write
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO suppliers (id, name, contact) VALUES (?, ?, ?) ON CONFLICT (id) DO NOTHING")) {
                ps.setInt(1, s1.getId());
                ps.setString(2, s1.getName());
                ps.setString(3, s1.getContact());
                ps.executeUpdate();

                ps.setInt(1, s2.getId());
                ps.setString(2, s2.getName());
                ps.setString(3, s2.getContact());
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO products (id, name, price, supplier_id) VALUES (?, ?, ?, ?) ON CONFLICT (id) DO NOTHING")) {
                ps.setInt(1, p1.getId());
                ps.setString(2, p1.getName());
                ps.setDouble(3, p1.getPrice());
                ps.setInt(4, p1.getSupplier().getId());
                ps.executeUpdate();

                ps.setInt(1, p2.getId());
                ps.setString(2, p2.getName());
                ps.setDouble(3, p2.getPrice());
                ps.setInt(4, p2.getSupplier().getId());
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO inventory (product_id, count) VALUES (?, ?) ON CONFLICT (product_id) DO NOTHING")) {
                ps.setInt(1, i1.getProduct().getId());
                ps.setInt(2, i1.getCount());
                ps.executeUpdate();

                ps.setInt(1, i2.getProduct().getId());
                ps.setInt(2, i2.getCount());
                ps.executeUpdate();
            }

            //read
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT p.name, i.count, p.price FROM inventory i JOIN products p ON i.product_id = p.id"
                 )) {
                while (rs.next()) {
                    System.out.println(
                            rs.getString("name") +
                                    " | count: " + rs.getInt("count") +
                                    " | total: " + (rs.getInt("count") * rs.getDouble("price"))
                    );
                }
            }

            //update
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE inventory SET count = ? WHERE product_id = ?")) {
                ps.setInt(1, 300);
                ps.setInt(2, 101);
                ps.executeUpdate();
            }

            //delte
            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM inventory WHERE product_id = ?")) {
                ps.setInt(1, 102);
                ps.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
