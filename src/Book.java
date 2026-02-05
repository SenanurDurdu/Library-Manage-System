
public class Book {
    
    private final String title;  
    private final String author;
    private int availableCopies;
    private int totalCopies;
    public static int totalBooks = 0; 

    public Book(String title, String author, int totalCopies) {
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        totalBooks++;  
    }
    public String getTitle() { // Getting title of the book.
        return title;
    }
    public String getAuthor() { // Getting author of the book.
        return author;
    }
    public int getTotalCopies() { // Getting the number of total copies of the book.
        return totalCopies;
    }
    public int getAvailableCopies() { // Getting the number of available copies of the book.
        return availableCopies;
    }
    public void increaseCopies(int newCopies) {  // Increasing the copies end of the adding.
        this.totalCopies += newCopies;
        this.availableCopies += newCopies;
    }
    public void returnBook() {  // Increasing the copies end of the borrowing.
        if (totalCopies > availableCopies) {
            availableCopies++;
        }
    }
    public boolean borrowBook() {  // Decreasing the copies end of the returning.
        if (availableCopies > 0) {
            availableCopies--;
            return true;
        }
        return false;
    }
    public static void printTotalBooks() {   // Printing the all book in the library.
        System.out.println("Total books in the library: " + totalBooks);
    }
}
