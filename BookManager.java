import java.util.Scanner;
public class BookManager {
    private BookType[] books = new BookType[50];
    private int count = 0;

    public BookManager(){
        count = 0;
    }
    private String[] splitBook(String line){
        return line.split(";");
    }
    public void readFile(Scanner file){
        while (count < books.length && file.hasNextLine()){
            String inputBook = file.nextLine();
            String [] bookInfo = splitBook(inputBook);
            BookType inventory = new BookType();
            inventory.setTitle(bookInfo[0]);
            inventory.setAuthor(bookInfo[1]);
            inventory.setPublisher(bookInfo[2]);
            inventory.setYear(Integer.parseInt(bookInfo[3]));
            inventory.setISBN(bookInfo[4]);
            inventory.setPrice(Double.parseDouble(bookInfo[5]));
            inventory.setQuantity(Integer.parseInt(bookInfo[6]));

            books[count] = inventory;
            count ++;

        }
    }
    public void updateQuant(String title, int quantity){
        int i;
        boolean found = false;
        for(i = 0; i < count; ++i){
            if (books[i].getTitle().equalsIgnoreCase(title)){
                books[i].setQuantity(quantity);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Book not found");
        }
    }
    public void bookSearch(String title) {
        int i;
        boolean found = false;
        for (i = 0; i < count; ++i) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                System.out.println(books[i]);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Book not found");
        }
    }
    public void printInArray(){
        int i;

        for(i = 0; i < count; ++i){
            if(books[i].getQuantity() >= 1){
                System.out.println(books[i]);
            }
        }
    }
    public void printArray(){
        int i;

        for(i = 0; i < count; ++i){
            System.out.println(books[i]);
        }
    }
}



