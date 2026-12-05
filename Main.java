import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        BookManager book = new BookManager();
        String userInput;
        String fileName;

        try {
            FileInputStream fis = new FileInputStream("bookData.txt");
            Scanner fileScn = new Scanner(fis);
            book.readFile(fileScn);
            fileScn.close();
        }catch(FileNotFoundException e){
            System.out.println("File not found");
        }

        do{
            System.out.println("------ Library Menu ------");
            System.out.println("a) SEARCH BOOKS");
            System.out.println("b) SEE INVENTORY");
            System.out.println("c) UPDATE IN STOCK BOOKS");
            System.out.println("d) PRINT ALL BOOKS");
            System.out.println("e) EXIT");

            userInput = scnr.nextLine().toLowerCase();

            try{
                switch(userInput) {
                    case "a":
                        System.out.println("Enter Book Title:");
                        String userTitle = scnr.nextLine();
                        book.bookSearch(userTitle);
                        break;
                    case "b":
                        book.printInArray();
                        break;
                    case "c":
                        System.out.println("Enter book Title: ");
                        String bookTitle = scnr.nextLine();
                        System.out.println("Updated Quantity:");
                        int inStock = scnr.nextInt();
                        scnr.nextLine();
                        book.updateQuant(bookTitle, inStock);
                        break;
                    case "d":
                        book.printArray();
                        break;
                    case "e":
                        System.out.println("Goodbye!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid menu option.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please try again.");
            }
        }while(!userInput.equals("e"));

    }
}