import java.util.ArrayList;

public class Order {
    private ArrayList<StoreItem> items;
    private boolean isMember;

    public Order(boolean isMember) {
        this.items = new ArrayList<>();
        this.isMember = isMember;
    }

    public void addItem(StoreItem item) {
        items.add(item);
    }

    public ArrayList<StoreItem> getItems() {
        return items;
    }

    public double calculateSubtotal() {
        double sum = 0.0;
        for (StoreItem item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

    public double calculateTotal(double taxRate) {
        double subtotal = calculateSubtotal();
        if (isMember) {
            subtotal *= 0.90; // 10% member discount
        }
        return subtotal * (1 + taxRate);
    }
}
