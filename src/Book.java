public class Book extends StoreItem{
    private String author;
    private String genre;

    public Book(String id, String name, double price, int stockCount, String author, String genre){
        super(id, name, price, stockCount);
        this.author = author;
        this.genre = genre;
    }
    public String getAuthor(){
        return author;
    }
    public String getGenre(){
        return genre;
    }
    @Override
    public String toString(){
        return super.toString() + " | Book by " + author + " (" + genre + ")";
    }
    //some more documentations
}

