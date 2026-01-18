package suppliers;
import partners.Partner;
import java.util.Objects;

public class Supplier extends Partner {

    public Supplier(int id, String name, String contact) {
        super(id, name, contact);
    }

    @Override
    public String getRole() {
        return "Supplier";
    }

    @Override
    public String toString() {
        return "Supplier{name='" + name + "', contact='" + contact + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Supplier)) return false;
        Supplier supplier = (Supplier) o;
        return id == supplier.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
