public class InventoryItem {
    private final String name;
    private final String sku;
    private int quantity;
    private final int reorderLevel;

    public InventoryItem(String name, String sku, int quantity, int reorderLevel) {
        this.name = name;
        this.sku = sku;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
    }

    public String getName() { return name; }
    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }
    public int getReorderLevel() { return reorderLevel; }

    public void updateQuantity(int delta) {
        this.quantity += delta;
    }

    public boolean isLowStock() {
        return quantity <= reorderLevel;
    }

    @Override
    public String toString() {
        return "Item{name='" + name + "', sku='" + sku + "', quantity=" + quantity +
                ", reorderLevel=" + reorderLevel + "}";
    }

    public String toFileRecord() {
        return name + "|" + sku + "|" + quantity + "|" + reorderLevel;
    }
}
