public abstract class StoreItem {
    private String id;
    private String name;
    private double price;
    private int stockCount;

    public StoreItem(String id, String name, double price, int stockCount){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockCount = stockCount;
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
    public int getStockCount(){
        return stockCount;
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
    @Override
    public String toString(){
        return String.format("[%s] %s - $%.2f (Stock %d)", id, name, price, stockCount);
    }
}


//some documentation