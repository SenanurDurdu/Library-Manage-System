import java.util.Date;

public class Transaction {

    public final User user;  // Getting user name from the User class. 
    public final Book book;  // Getting book name from the Book class. 
    public final String transactionType; // Transaction types borrow or return.
    public final Date transactionDate; // Transaction Date.

    public Transaction(User user, Book book, String transactionType) {
        this.user = user;
        this.book = book;
        this.transactionType = transactionType;
        this.transactionDate = new Date();
    } 
} 