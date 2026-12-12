public class CafeItem extends StoreItem {
    private String category;
    private boolean isIcedOrWarmed;
    private int calories;

    // Constructor 1: Full details
    public CafeItem(String id, String name, double price, int stockCount, String category, boolean isIcedOrWarmed, int calories){
        super(id, name, price, stockCount);
        this.category = category;
        this.isIcedOrWarmed = isIcedOrWarmed;
        this.calories = calories;
    }
    // Constructor 2 (Overloaded): Default 150 calories
    public CafeItem(String id, String name, double price, int stockCount, String category, boolean isIcedOrWarmed){
        this(id, name, price, stockCount, category, isIcedOrWarmed, 150);
    }
    public String getCategory(){
        return category;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public boolean isIcedOrWarmed(){
        return isIcedOrWarmed;
    }
    public void setIcedOrWarmed(boolean iceOrWarmed){
        isIcedOrWarmed = iceOrWarmed;
    }
    public int getCalories(){
        return calories;
    }
    public void setCalories(int calories) {
        if (calories >= 0){
            this.calories = calories;
        }
    }

    /**
     * Brain method: Uses String equalsIgnoreCase and if-else-if
     * to determine prep time in minutes based on ite category and temperature
     */
    public int estimatePrepMinutes(){
if (category.equalsIgnoreCase("Drink") && isIcedOrWarmed){
return 4;
} else if (category.equalsIgnoreCase("Pastry") && isIcedOrWarmed){
return 2;
} else {
return 1;
}
}
@Override
public String toString(){
String prep = isIcedOrWarmed ? "Iced/Warmed" : "Standard";
return super.toString() + " | " + category + " (" + prep + ", " + calories + " cal)";
}
}
