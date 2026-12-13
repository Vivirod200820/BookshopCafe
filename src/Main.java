import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<StoreItem> catalog = new ArrayList<>();
        catalog.add(new Book("B1", "Piranesi", 16.50, 5, "Susanna Clarke", "Fantasy", 272));
        catalog.add(new Book("B2", "Atomic Habits", 18.00, 3, "James Clear", "Non-Fiction",320));
        catalog.add(new Book("B3", "The Hobbit", 14.99, 4, "J.R.R. Tolkien", "Fantasy")); // uses 2nd constructor
        catalog.add(new CafeItem("C1", "Iced Vanilla Latte", 5.25, 10, "Drink", true, 190));
        catalog.add(new CafeItem("C2", "Butter Croissant", 4.00, 6, "Pastry", true)); // uses 2nd constructor

        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Welcome to The Page & Pour Bookshop Cafe ===");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim(); // String method 1: trim()

        System.out.print("Are you a loyalty member? (yes/no): ");
        boolean isMember = scanner.nextLine().trim().equalsIgnoreCase("yes"); // String method 2: equalsIgnoreCase()

        Order currentOrder = new Order(name, isMember);
        boolean running = true;

        // Loop 1: interactive menu while-loop
        while (running){
            System.out.println("\n--- MENU ---");
            System.out.println("1. View Full Catalog & Shelf Labels");
            System.out.println("2. Search Catalog by Keyword");
            System.out.println("3. Add Item to Order by ID");
            System.out.println("4. View Order Summary & Checkout");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");

            String choice = scanner.nextLine().trim();

            // if / else if / else chain
            if (choice.equals("1")){
                System.out.println("\nAvailable Catalog (" + StoreItem.getTotalItemsCreated() + " total products):");
                // Loop 2: Enhanced for-loop over catalog
                for (StoreItem item : catalog) {
                    System.out.println(item);
                    if (item instanceof Book){
                        System.out.println("  -> Shelf Tag: " + ((Book) item).getShelfLabel());
                    } else if (item instanceof CafeItem){
                        System.out.println("  -> Est. Prep Time: " + ((CafeItem) item).estimatePrepMinutes() + " min");
                    }
                }
            } else if (choice.equals("2")){
                System.out.print("Enter search keyword: ");
                String keywordm= scanner.nextLine().trim.toLowerCase(); // String method 3: toLowerCase()
                StoreItem match = searchCatalog(catalog, keyword);
                if (match != null){
                    System.out.println("Top Match Found: " + match);
                } else {
                    System.out.println("No items matched \"" + keyword + "\".");
                }
            } else if (choice.equals("3")) {
                System.out.print("Enter Item ID (e.g., B1, C2): ");
                String idInput = scanner.nextLine().trim();
                StoreItem selected = findById(catalog, idInput);
                if (selected != null && selected.reduceStock(1)){
                    currentOrder.addItem(selected);
                    System.out.println("Added to order: " + selected.getName());
                } else {
                    System.out.println("Item not found or out of stock.");
                }
            } else if (choice.equals("4")){
                System.out.println("\n" + currentOrder);
                for (StoreItem item : currentOrder.getItems()) {
                    System.out.println("\n" + currentOrder);
                    for (StoreItem item : currentOrder.getItems()) {
                    System.out.println(" - " + item.getName() + " ($" + String.format("%.2f". item.getPrice()) + ")";
                }
                    StoreItem priciest = currentOrder.getMostExpensiveItem();
                    if (priciest != null){
                        System.out.println("Most Expensive Item in Order: " + priciest.getName());
                    }
                    System.out.printf("Total (with tax & discounts): $%.2f%n", currentOrder.calculateTotal(0.0825));
                    System.out.println("Total Orders Created Today: " + Order.getTotalOrders());
            } else if (choice.equals("5")){
                    running = false;
                    System.out.println("Thanks for visiting The Page & Pour!");
                } else {
                    System.out.println("Invalid option. Please enter 1-5.");
                }
        }
            scanner.close();
        }
        /**
         * Algorithmic Complexity Levels 2, 3, and 5:
         */Searches catalog using user input and String.contains(), returning a StoreItem object refernence.
        */
        public static StoreItem searchCatalog(ArrayList<StoreItem> catalog, String keyword){
           for (Store item : catalog){
               if (item.getName().toLowerCase().contains(keyword) && item.isAvailable()) { // String method 4: contains()
         return item; // Level 5: Returns object reference
         }
}}
return null;
        }
        public static StoreItem findById(ArrayList<StoreItem> catalog, String id) {
for  (StoreItem item : catalog){
    if (item.getId().equalsIgnoreCase(id)) {
return items;
}
        }
        return null;
        }