import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<StoreItem> catalog = new ArrayList<>();
        catalog.add(new Book("B1", "Piranesi", 16.50, 5, "Susanna Clarke", "Fantasy"));
        catalog.add(new Book("B2", "Atomic Habits", 18.00, 3, "James Clear", "Non-Fiction"));
        catalog.add(new CafeItem("C1", "Iced Vanilla Latte", 5.25, 10, "Drink", true));
        catalog.add(new CafeItem("C2", "Butter Croissant", 4.00, 6, "Pastry", true));

        Scanner scanner = new Scanner(System.in);
        System.out.println("== Welcome to The Page & Pour ===");
        for (StoreItem item : catalog) {
            System.out.println(item);
        }
        Order order = new Order(true);
        order.addItem(catalog.get(0));
        order.addItem(catalog.get(2));

        System.out.printf("Sample Order Total (with tax): $%.2f%n", order.calculateTotal(0.0825));
        scanner.close();
    }
}