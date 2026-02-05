
public class Library {

    private static Book[][] shelves; // List of shelves.
    private static final int SHELF_CAPACITY = 4; // The shelf can include max 4 books.
    private int shelfCount = 10;  // Starting with 10 shelves.
    private int userCount = 0; // Number of registed count.
    private int transactionCount = 0; // Number of transaction count.
    private User[] users; // List of users. 
    private Transaction[] transactions; // List of transactions.

    public Library() {
        shelves = new Book[shelfCount][];  // Shelves array.
        for (int i = 0; i < shelfCount; i++) {
            shelves[i] = new Book[SHELF_CAPACITY];
        }
        users = new User[150];  // Array to store up max 150 user.
        transactions = new Transaction[400]; // Array to store up max 400 transaction.
    }

    public void addBook(Book book) {
        for (int i = 0; i < shelves.length; i++) {
            for (int j = 0; j < SHELF_CAPACITY; j++) {
                if (shelves[i][j] == null) {
                    shelves[i][j] = book;
                    System.out.println("Book ''" + book.getTitle() + "'' by " + book.getAuthor() + " has been added to the system.");
                    return;
                }
            }
        }
        locationNewShelf();
        shelves[shelves.length - 1][0] = book;
        System.out.println("New shelf added. Book ''" + book.getTitle() + "'' placed.");
    }
    private void locationNewShelf() {  // Adding the new shalves when shelves not enough for storing.
        Book[][] newShelves = new Book[shelves.length + 1][SHELF_CAPACITY];
        for (int i = 0; i < shelves.length; i++) {
            System.arraycopy(shelves[i], 0, newShelves[i], 0, SHELF_CAPACITY); 
        }
        shelves = newShelves;
        System.out.println("New shelf added.");
    }
    public void registerUser(String name, String email) {
        for (int i = 0; i < userCount; i++) {
            User user = users[i];
            if (user.getEmails().equals(email)) { // If  users emails same each other, say the user already in the system.
                System.out.println("User ''" + name + "'' with this email already exists.");
                return;
            }
        }
        users[userCount++] = new User(name, email); // If user is new on the system, complete the registering.
        System.out.println("User ''" + name + "'' has been registered to the system.");
    }
    public void borrowBook(String email, String title, String author) {
        User user = findingUsers(email);
        if (user == null) {  // If user equals to null , its mean user not in the system before.
            System.out.println("User not found!!!!.");
            return;
        }
        if (!user.borrowLimit()) { // Limit of the borrowing books.
            System.out.println("User cannot borrow more than 3 books from the library.");
            return;
        }
        Book book = findingBooks(title, author);
        if (book == null || !book.borrowBook()) { // İf  book is not in the library or not same the selection , say not available.
            System.out.println("Book ''" + title + "'' not available for borrowing.");
            return;
        }

        user.borrowBook(book);
        transactions[transactionCount++] = new Transaction(user, book, "Borrow");  // Writing borrow part on the output.
        System.out.println("Book ''" + book.getTitle() + "'' has been borrowed by user ''" + user.getNames() + "''.");
    }
    public void returnBook(String email, String title, String author) {
        User user = findingUsers(email);
        if (user == null) { // If user equals to null , its mean user not in the system before.
            System.out.println("User not found!!!.");
            return;
        }
        Book book = findingBooks(title, author);
        if (book == null) {  // İf  book is not in the library or not same the selection , say not available.
            System.out.println("Book '" + title + "'' not found in the library.");
            return;
        }
        boolean hasBorrowedBook = false;
        for (int i = 0; i < user.getBorrowedBooks().length; i++) {
            if (user.getBorrowedBooks()[i] != null && user.getBorrowedBooks()[i].equals(book)) {
                hasBorrowedBook = true;
                break;
            }
        }
        if (!hasBorrowedBook) { // If user has not borrow the correct book write it.
            System.out.println("Book ''" + title + "'' has not been borrowed by user ''" + user.getNames() + "''.");
            return;
        }

        book.returnBook();
        user.returnBook(book);
        transactions[transactionCount++] = new Transaction(user, book, "Return");
        System.out.println("Book ''" + book.getTitle() + "'' has been returned by user ''" + user.getNames() + "''.");
    }

    public void displayBooks() {  // Show the all book in the library.
        System.out.println("Books in the Library:");
        for (int i = 0; i < shelves.length; i++) {
            for (int j = 0; j < SHELF_CAPACITY; j++) {
                Book book = shelves[i][j];
                if (book != null) {
                    System.out.println(book.getTitle() + " - " + book.getAuthor() + " - " + book.getAvailableCopies() + " copies are available.");
                }
            }
        }
    }
    public void displayTransactions() {  // Show the all transactions .
        for (int i = 0; i < transactionCount; i++) {
            Transaction transaction = transactions[i];
            System.out.println("''" + transaction.book.getTitle() + "'' book "+ transaction.transactionType + "ed by ''" + transaction.user.getNames() + "'' at : " + transaction.transactionDate);
        }
    }
    private User findingUsers(String email) { // Find the user on the system with emails.
        for (int i = 0; i < userCount; i++) {
            User user = users[i];
            if (user.getEmails().equals(email)) {
                return user;
            }
        }
        return null;
    }
    private Book findingBooks(String title, String author) { // Find books on the system with name and author of the book.
        for (int i = 0; i < shelves.length; i++) {
            for (int j = 0; j < SHELF_CAPACITY; j++) {
                if (shelves[i][j] != null && shelves[i][j].getTitle().equals(title) && shelves[i][j].getAuthor().equals(author)) {
                    return shelves[i][j];
                }
            }
        }
        return null;
    }
    public static void printTotalBooksAndUsers() { // Write the total count of books and users in the system.
        Book.printTotalBooks();
        User.printTotalUsers();
    }
}
