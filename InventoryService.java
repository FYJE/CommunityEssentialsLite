import java.util.HashMap;

public class InventoryService {
    private HashMap<String, Integer> inventory; 

    public InventoryService() {
        this.inventory = new HashMap<>();
    }

    public void addDonation(Donation d) {
        for (String category : d.getItems().keySet()) {
            int qty = d.getItems().get(category);
            inventory.put(category, inventory.getOrDefault(category, 0) + qty);
        }
        System.out.println("Donation added: " + d.getDonationId());
    }

    public int stockByCategory(String category) {
        return inventory.getOrDefault(category, 0);
    }

    public HashMap<String, Integer> snapshot() {
        return new HashMap<>(inventory);
    }

    public void decrement(String category, int qty) {
        if (inventory.containsKey(category)) {
            int current = inventory.get(category);
            if (current >= qty) {
                inventory.put(category, current - qty);
            } else {
                System.out.println("Not enough stock for category: " + category);
            }
        } else {
            System.out.println("Category not found: " + category);
        }
    }
}
