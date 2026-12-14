import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<StoreItem> catalog = new ArrayList<>();
        // Books
        catalog.add(new Book("B1", "Piranesi", 16.50, 5, "Susanna Clarke", "Fantasy", 272));
        catalog.add(new Book("B2", "Atomic Habits", 18.00, 3, "James Clear", "Non-Fiction", 320));
        catalog.add(new Book("B3", "The Hobbit", 14.99, 4, "J.R.R. Tolkien", "Fantasy")); // uses 2nd constructor
        catalog.add(new Book("B4", "Legends & Lattes", 17.00, 6, "Travis Baldree", "Cozy Fantasy", 304));
        catalog.add(new Book("B5", "Before the Coffee Gets Cold", 15.50, 5, "Toshikazu Kawaguchi", "Magical Realsim", 272));
        // Drinks
        catalog.add(new CafeItem("C1", "Iced Vanilla Latte", 5.25, 10, "Drink", true, 190));
        catalog.add(new CafeItem("C2", "Honey Lavender Oat Matcha", 6.25, 7, "Drink", false, 180 ));
        catalog.add(new CafeItem("C3","Brown Sugar Cinnamon Cold Brew", 5.50, 9, "Drink", true, 140 ));
        catalog.add(new CafeItem("C4", "Strawberry Matcha", 5.50, 10, "Drink", true, 175));
        // Pastries
        catalog.add(new CafeItem("P1", "Warm Butter Croissant", 4.00, 6, "Pastry", true));
        catalog.add(new CafeItem("P2", "Cardamom Cinnamon Bun", 4.75, 5, "Pastry", true, 340));
        catalog.add(new CafeItem("P3", "Almond Pistachio Croissant", 5.25, 4, "Pastry", true, 390));
        catalog.add(new CafeItem("P4", "Matcha White Chocolate Scone", 4.25, 6, "Pastry", false, 310));
        catalog.add(new CafeItem("P5", "Butter Croissant", 4.00, 6, "Pastry", true)); // uses 2nd constructor

        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Welcome to The Page & Pour Bookshop Cafe ===");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim(); // String method 1: trim()

        System.out.print("Are you a loyalty member? (yes/no): ");
        boolean isMember = scanner.nextLine().trim().equalsIgnoreCase("yes"); // String method 2: equalsIgnoreCase()

        Order currentOrder = new Order(name, isMember);
        boolean running = true;

        // Loop 1: interactive menu while-loop
        while (running) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. View Full Catalog & Shelf Labels");
            System.out.println("2. Search Catalog by Keyword");
            System.out.println("3. Add Item to Order by ID");
            System.out.println("4. View Order Summary & Checkout");
            System.out.println("5. Exit");
            System.out.println("6. Visit Cafe Front & Book Pairings");
            System.out.print("Choose an option (1-6): ");

            String choice = scanner.nextLine().trim();

            // if / else if / else chain
            if (choice.equals("1")) {
                System.out.println("\nAvailable Catalog (" + StoreItem.getTotalItemsCreated() + " total products):");
                // Loop 2: Enhanced for-loop over catalog
                for (StoreItem item : catalog) {
                    System.out.println(item);
                    if (item instanceof Book) {
                        System.out.println("  -> Shelf Tag: " + ((Book) item).getShelfLabel());
                    } else if (item instanceof CafeItem) {
                        System.out.println("  -> Est. Prep Time: " + ((CafeItem) item).estimatePrepMinutes() + " min");
                    }
                }
            } else if (choice.equals("2")) {
                System.out.print("Enter search keyword: ");
                String keyword = scanner.nextLine().trim().toLowerCase(); // String method 3: toLowerCase()
                StoreItem match = searchCatalog(catalog, keyword);
                if (match != null) {
                    System.out.println("Top Match Found: " + match);
                } else {
                    System.out.println("No items matched \"" + keyword + "\".");
                }
            } else if (choice.equals("3")) {
                System.out.print("Enter Item ID (e.g., B1, C2): ");
                String idInput = scanner.nextLine().trim();
                StoreItem selected = findById(catalog, idInput);
                if (selected != null && selected.reduceStock(1)) {
                    currentOrder.addItem(selected);
                    System.out.println("Added to order: " + selected.getName());
                } else {
                    System.out.println("Item not found or out of stock.");
                }
            } else if (choice.equals("4")) {
                System.out.println("\n" + currentOrder);
                for (StoreItem item : currentOrder.getItems()) {
                    System.out.println(" - " + item.getName() + " ($" + String.format("%.2f", item.getPrice()) + ")");
                }
                StoreItem priciest = currentOrder.getMostExpensiveItem();
                if (priciest != null) {
                    System.out.println("Most Expensive Item in Order: " + priciest.getName());
                }
                System.out.printf("Total (with tax & discounts): $%.2f%n", currentOrder.calculateTotal(0.0825));
                System.out.println("Total Orders Created Today: " + Order.getTotalOrders());
            } else if (choice.equals("6")) {
                showCafeFront(catalog, currentOrder, scanner);
            } else if (choice.equals("5")) {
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
     * Searches catalog using user input and String.contains(), returning a StoreItem object reference.
     */
    public static StoreItem searchCatalog(ArrayList<StoreItem> catalog, String keyword) {
        for (StoreItem item : catalog) {
            if (item.getName().toLowerCase().contains(keyword) && item.isAvailable()) { //String method 4: contains ()
                return item; // Level 5: Returns object reference
            }
        }
        return null;
    }

    public static StoreItem findById(ArrayList<StoreItem> catalog, String id) {
        for (StoreItem item : catalog) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Displays a cozy cafe front scene, lets the customer pick a reading nook,
     * recommends a Book + CafeItem pairing based on mood, and adds it to the order.
     */
    public static void showCafeFront(ArrayList<StoreItem> catalog, Order currentOrder, Scanner scanner) {
        Book featuredBook = null;
        CafeItem featuredCafe = null;
        for (StoreItem item : catalog) {
            if (item instanceof Book && featuredBook == null && item.isAvailable()) {
                featuredBook = (Book) item;
            } else if (item instanceof CafeItem && featuredCafe == null && item.isAvailable()) {
                featuredCafe = (CafeItem) item;
            }
        }
        System.out.println("\n===================================================");
        System.out.println("           ~ THE PAGE & POUR BOOKSHOP CAFE ~        ");
        System.out.println("      ( (                                           ");
        System.out.println("       ) )   Fresh matcha whisked | Warm pastries   ");
        System.out.println("    ......... Rain tapping gently on the bay window" );
        System.out.println("    |       |]                                      ");
        System.out.println("    \\      /                                      ");
        System.out.println("    `_______'                                       ");
        System.out.println("   Warm lights on | Espresso machine humming     "   );
        System.out.println("=====================================================");

        System.out.println("Pick your cozy spot today:");
        System.out.println("  1. Rainy Bay Window Seat");
        System.out.println("  2. Velvet Armchair by the Bookshelves");
        System.out.println("  3. Sunny Garden Patio Table");
        System.out.println("Where would you like to sit? (1-3): ");
        String seatChoice = scanner.nextLine().trim();

        String seatName;
        String recommendedBookId;
        String recommendedCafeId;

        if (seatChoice.equals("1")){
            seatName = "Rainy Bay Window Seat";
            recommendedBookId = "B5";
            recommendedCafeId = "C3";
        } else if (seatChoice.equals("2")){
            seatName = "Velvet Armchair by the Bookshelves";
            recommendedBookId = "B4";
            recommendedCafeId = "P2";
        } else {
            seatName = "Sunny Garden Patio Table";
            recommendedBookId = "B1";
            recommendedCafeId = "C2";
        }

        StoreItem bookMatch = findById(catalog, recommendedBookId);
        StoreItem cafeMatch = findById(catalog, recommendedCafeId);

        System.out.println("\nYou're settled into the " + seatName + "!");

        if (bookMatch != null && cafeMatch != null && bookMatch.isAvailable() && cafeMatch.isAvailable()) {
            double comboPrice = bookMatch.getPrice() + cafeMatch.getPrice() - 1.50;
            System.out.println("Curated Cozy Pairing for your spot:");
            System.out.println("  Book : " + bookMatch.getName());
            System.out.println("  Treat: " + cafeMatch.getName());
            System.out.printf("  Pairing Bundle Total (includes $1.50 combo discount): $%.2f%n", comboPrice);

            System.out.print("Would you like us to bring this pairing to your table? (yes/no): ");
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase("yes")) {
                bookMatch.reduceStock(1);
                cafeMatch.reduceStock(1);
                currentOrder.addItem(bookMatch);
                currentOrder.addItem(cafeMatch);
                System.out.println("Added " + bookMatch.getName() + " (Stock left: " + bookMatch.getStockCount() + ") and "
                        + cafeMatch.getName() + " (Stock left: " + cafeMatch.getStockCount() + ") to you order!");
            }
        }
        if (featuredBook != null && featuredCafe != null) {
            double pairPrice = featuredBook.getPrice() + featuredCafe.getPrice() - 1.50;
            System.out.println("Today's Reading & Sipping Pairing:");
            System.out.println("  Book : " + featuredBook.getName() + " by " + featuredBook.getAuthor());
            System.out.println("  Cafe : " + featuredCafe.getName() + " (" + featuredCafe.getCategory() + ")");
            System.out.printf("  Combo Deal Price (with $1.50 pairing discount): $%.2f%n", pairPrice);

            System.out.print("Add this pairing to your order? (yes/no): ");
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase("yes")) {
                if (featuredBook.reduceStock(1) && featuredCafe.reduceStock(1)) {
                    currentOrder.addItem(featuredBook);
                    currentOrder.addItem(featuredCafe);
                    System.out.println("Added both " + featuredBook.getName() + " and " + featuredCafe.getName() + " to your order!");
                } else {
                    System.out.println("Sorry, one of the pairing items just ran out of stock,");
                }
            }
        } else {
            System.out.println("Our shelves and espresso bar are restocking right now!");
        }
    }
}
