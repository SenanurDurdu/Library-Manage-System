
public class User {
   
    private final String name;
    private final String email;
    private final Book[] borrowedBooks = new Book[3]; // Book array should include maximum 3 books.
    public static int totalUsers = 0;  // Keeping number of total user as a static.

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        totalUsers++;    // End of the each register , increase the number of users.
    }
    public String getNames() { // Getting user's name.
        return name;
    }
    public String getEmails() { // Getting user's email.
        return email;
    }
    public Book[] getBorrowedBooks() { // Getting the array of the borrowed books.
        return borrowedBooks;
    }
    public boolean borrowLimit() { //  The user can borrow max 3 book.
        for (Book book : borrowedBooks) {
            if (book == null) {
                return true;
            }
        }
        return false;
    }
    public void borrowBook(Book book) { 
        for (int i = 0; i < borrowedBooks.length; i++) {
            if (borrowedBooks[i] == null) { // If we have a null this book adding the null place.
                borrowedBooks[i] = book; // Then the book assigned in  the array.
                break; // after borrow transaction is completed.
            }
        }
    }
    public void returnBook(Book book) {
        for (int i = 0; i < borrowedBooks.length; i++) {
            if (borrowedBooks[i] != null && borrowedBooks[i].equals(book)) { // if book is same with book that in the array , book remove.
                borrowedBooks[i] = null; // then book returned because of that array will be empty.
                break; // after return transaction is completed.
            }
        }
    }
    public static void printTotalUsers() {  // Static method , and the total user count.
        System.out.println("Total users registered: " + totalUsers);
    }
}
