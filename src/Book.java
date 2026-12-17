public class Book extends StoreItem{
    private String author;
    private String genre;
    private int pageCount;

    // Constructor 1: Full details
    public Book(String id, String name, double price, int stockCount, String author, String genre, int pageCount){
        super(id, name, price, stockCount);
        this.author = author;
        this.genre = genre;
        this.pageCount = pageCount;
    }
    // Constructor 2 (Overloaded): Default pageCount of 250 when unknown
    public Book(String id, String name, double price, int stockCount, String author, String genre){
        this(id, name, price, stockCount, author, genre, 250);
    }
    public String getAuthor(){
        return author;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public String getGenre(){
        return genre;
    }
    public void setGenre(String genre){
        this.genre = genre;
    }
    public int getPageCount(){
        return pageCount;
    }
    public void setPageCount(int pageCount){
        if (pageCount > 0){
            this.pageCount = pageCount;
        }
    }

    /**
     * Brain method: Uses String methods (toUpperCase, substring, length)
     * and if-else-if logic to classify book length and build a shelf label.
     */
    public String  getShelfLabel(){
        String code = genre.length() >= 3 ? genre.substring(0, 3).toUpperCase() : genre.toUpperCase();
        String lengthTag;
        if (pageCount < 200) {
            lengthTag = "Quick Read";
        } else if (pageCount <= 400){
            lengthTag = "Standard Read";
        } else {
            lengthTag = "Epic Read";
        }
        return "[" + code + "] " + getName() + " (" + lengthTag + ")";
    }
    @Override
    public String toString(){
        return super.toString() + " | Book by " + author + " (" + genre + ")" + " (" + pageCount + " pgs)";
    }
}

