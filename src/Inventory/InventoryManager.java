package Inventory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InventoryManager {
    private List<Inventory> inventoryList = new ArrayList<>();

    public void addInventory(Inventory inventory){
        inventoryList.add(inventory);
    }
    public Inventory findByProductName(String name) {
        for (Inventory inv : inventoryList) {
            if (inv.getProduct().getName().equalsIgnoreCase(name)) {
                return inv;
            }
        }
        return null;
    }

    public List<Inventory> filterByMinCount(int minCount) {
        List<Inventory> result = new ArrayList<>();
        for (Inventory inv : inventoryList) {
            if (inv.getCount() >= minCount) {
                result.add(inv);
            }
        }
        return result;
    }

    public void sortByTotalValue() {
        inventoryList.sort(
                Comparator.comparingDouble(Inventory::calculateTotalValue)
        );
    }

    public List<Inventory> getAll() {
        return inventoryList;
    }
}
