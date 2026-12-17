import java.util.ArrayList;

public class Order {
    // Static variable tracking total orders created
    private static int totalOrders = 0;
    private String customerName;
    private ArrayList<StoreItem> items;
    private boolean isMember;

    // Constructor 1: Named customer
    public Order(String customerName, boolean isMember){
        this.customerName = customerName;
        this.isMember = isMember;
        this.items = new ArrayList<>();
        totalOrders++;
    }

    // Constructor 2 (Overloaded): Guest order
    public Order(boolean isMember) {
        this("Guest", isMember);
    }
    public static int getTotalOrders(){
        return totalOrders;
    }
    public String getCustomerName(){
        return customerName;
    }
    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }
    public boolean isMember(){
        return isMember;
    }
    public void setMember(boolean member){
        isMember = member;
    }
    public ArrayList<StoreItem> getItems(){
        return items;
    }
    public void addItem(StoreItem item) {
        if (item != null && item.isAvailable()){
            items.add(item);
        }
    }

    /**
     * Brain method (Algorithmic Complexity Level 1 & 2l
     * Loops through items to sum prices and checks with boolean operators (&&)
     * whether the order qualifies for a Book + Cafe combo bonus.
     */
    public double calculateSubtotal(){
        double sum = 0.0;
        boolean hasBook = false;
        boolean hasCafeItem = false;

        for (StoreItem item : items){
            sum += item.getPrice();
            // Level 1 & Level 2: Conditional inside loop with boolean operators
            if (item instanceof Book && item.getPrice() > 0){
                hasBook = true;
            } else if (item instanceof CafeItem && item.getPrice() > 0){
                hasCafeItem = true;
            }
        }
        // Combo discount if customer buys BOTH a Book and CafeItem
        if (hasBook && hasCafeItem){
            sum -= 1.50;
        }
        return Math.max(0.0, sum);
    }

    public double calculateTotal(double taxRate){
        double subtotal = calculateSubtotal();
        if (isMember){
            subtotal *= 0.90; // 10% member discount
        }
        return subtotal * (1 + taxRate);
    }
        /**
        * Brain Method (Algorithmic Complrxity Level 4 & 5):
         * Compares reference objects using isMoreExpensiveThan() and
         * returns a reference to the most expensive StoreItem in the order.
         */
        public StoreItem getMostExpensiveItem(){
        if (items.isEmpty()){
            return null;
        }
        StoreItem priciest = items.get(0);
        for (int i = 1; i < items.size(); i++){
            StoreItem current = items.get(i);
            // Level 4: Comparing two reference objects with student created method
                if (current.isMoreExpensiveThan(priciest)){
                    priciest = current;
                }
            }
        // Level 5: Returning a reference to an object
            return priciest;
}
@Override
public String toString(){
        return "Order for " + customerName + " | Items: " + items.size() + " | Member: " + isMember;}
}
