public class Item {
    private String itemId;
    private String name;
    private String category;
    private int quantityOnHand;

    public Item(String itemId, String name, String category, int quantityOnHand) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.quantityOnHand = quantityOnHand;
    }

    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantityOnHand() {
        return quantityOnHand;
    }

    public void addQuantity(int qty) {
        this.quantityOnHand += qty;
    }

    public void reduceQuantity(int qty) {
        this.quantityOnHand -= qty;
    }

    @Override
    public String toString() {
        return "Item ID: " + itemId +
               "\nName: " + name +
               "\nCategory: " + category +
               "\nQuantity on Hand: " + quantityOnHand;
    }
}
