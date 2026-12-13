public abstract class StoreItem {
    // Static variable tracking total StoreItem objects created across the shop
    private static int totalItemsCreated = 0;
    private String id;
    private String name;
    private double price;
    private int stockCount;

    public StoreItem(String id, String name, double price, int stockCount){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockCount = stockCount;
        totalItemsCreated++;
    }
    public static int getTotalItemsCreated(){
        return totalItemsCreated;
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        if (price >= 0){
            this.price = price;
        }
    }
    public int getStockCount(){
        return stockCount;
    }
    public void setStockCount(int stockCount){
        if (stockCount >= 0){
            this.stockCount = stockCount;
        }
    }
    public boolean isAvailable(){
        return stockCount > 0;
    }
    public boolean  reduceStock(int qty){
        if (qty > 0 && qty <= stockCount){
            stockCount -= qty;
            return true;
        }
        return false;
    }
    public void restock(int qty){
        if (qty > 0) {
            stockCount += qty;
        }
    }

    /**
     * Algorithmic Complexity Level 4:
     * Compares this StoreItem reference object to another StoreItem object by price.
     */
    public boolean isMoreExpensiveThan(StoreItem other) {
        if (other == null) {
            return true;
        }
        return this.price > other.getPrice();
    }
    @Override
    public String toString(){
        return String.format("[%s] %s - $%.2f (Stock %d)", id, name, price, stockCount);
    }
}


//some documentation