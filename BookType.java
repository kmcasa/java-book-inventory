public class BookType {
    private String title;
    private String author;
    private String publisher;
    private int year;
    private String ISBN;
    private double price;
    private int quantity;


    public BookType() {
        title = "";
        author = "";
        publisher = "";
        year = 0;
        ISBN = "";
        price = 0.0;
        quantity = 0;
    }
    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public String getAuthor(){
        return author;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public String getPublisher(){
        return publisher;
    }
    public void setPublisher(String publisher){
        this.publisher = publisher;
    }
    public int getYear(){
        return year;
    }
    public void setYear(int year){
        this.year = year;
    }
    public String getISBN(){
        return ISBN;
    }
    public void setISBN(String ISBN){
        this.ISBN = ISBN;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    @Override
    public String toString(){
        return title + " | " + author + " | " + ISBN + " | $" + price + " | Qty: " + quantity;
    }
}

