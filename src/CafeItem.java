public class CafeItem extends StoreItem {
    private String category;
    private boolean isIcedOrWarmed;

    public CafeItem(String id, String name, double price, int stockCount, String category, boolean isIcedOrWarmed){
        super(id, name, price, stockCount);
        this.category = category;
        this.isIcedOrWarmed = isIcedOrWarmed;
    }
    public String getCateegory(){
        return category;
    }
    public boolean isIcedOrWarmed(){
        return isIcedOrWarmed;
    }
    @Override
    public String toString(){
        String prep = isIcedOrWarmed ? "Iced/Warmed" : "Standard";
        return super.toString() + " | " + category + " (" + prep + ")";
    }
}
