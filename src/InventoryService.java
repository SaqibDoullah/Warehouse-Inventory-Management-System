import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class InventoryService {
    private final List<InventoryItem> items = new ArrayList<>();

    public void seedSampleData() {
        items.add(new InventoryItem("Laptop Charger", "SKU-1001", 25, 10));
        items.add(new InventoryItem("Wireless Mouse", "SKU-1002", 8, 10));
        items.add(new InventoryItem("Keyboard", "SKU-1003", 14, 5));
    }

    public void addItem(InventoryItem item) {
        items.add(item);
        System.out.println("Item added successfully.");
    }

    public void updateStock(String sku, int delta) {
        InventoryItem item = findBySku(sku);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }
        item.updateQuantity(delta);
        System.out.println("Stock updated: " + item);
    }

    public void printItems() {
        if (items.isEmpty()) {
            System.out.println("No items available.");
            return;
        }
        for (InventoryItem item : items) {
            System.out.println(item);
        }
    }

    public void printLowStockItems() {
        boolean found = false;
        for (InventoryItem item : items) {
            if (item.isLowStock()) {
                System.out.println(item);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No low stock items.");
        }
    }

    private InventoryItem findBySku(String sku) {
        return items.stream()
                .filter(item -> item.getSku().equalsIgnoreCase(sku))
                .findFirst()
                .orElse(null);
    }

    public void saveToFile(String filePath) {
        try {
            Path path = Path.of(filePath);
            Files.createDirectories(path.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(path)) {
                for (InventoryItem item : items) {
                    writer.write(item.toFileRecord());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to save inventory: " + e.getMessage());
        }
    }
}
