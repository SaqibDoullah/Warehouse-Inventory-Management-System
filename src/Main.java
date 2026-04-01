import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryService service = new InventoryService();
        service.seedSampleData();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Warehouse Inventory Management ===");
            System.out.println("1. View Items");
            System.out.println("2. Add Item");
            System.out.println("3. Update Stock");
            System.out.println("4. View Low Stock Items");
            System.out.println("5. Save & Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> service.printItems();
                case "2" -> {
                    System.out.print("Item name: ");
                    String name = scanner.nextLine();
                    System.out.print("SKU: ");
                    String sku = scanner.nextLine();
                    System.out.print("Quantity: ");
                    int qty = Integer.parseInt(scanner.nextLine());
                    System.out.print("Reorder level: ");
                    int reorder = Integer.parseInt(scanner.nextLine());
                    service.addItem(new InventoryItem(name, sku, qty, reorder));
                }
                case "3" -> {
                    System.out.print("SKU: ");
                    String sku = scanner.nextLine();
                    System.out.print("Change in quantity (+/-): ");
                    int delta = Integer.parseInt(scanner.nextLine());
                    service.updateStock(sku, delta);
                }
                case "4" -> service.printLowStockItems();
                case "5" -> {
                    service.saveToFile("data/inventory.txt");
                    System.out.println("Inventory saved. Goodbye.");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
