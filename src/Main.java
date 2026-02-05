import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner input = new Scanner(System.in);
        int selection;

        System.out.println("||* ONLINE LIBRARY SYSTEM *||");
        

        do {     
            System.out.println(" \n--> Select an option from the list : ");    // Firstly showing the list.
            System.out.println("\n1 - Add a New Book :");
            System.out.println("2 - Register a New User :");
            System.out.println("3 - Borrow a Book :");
            System.out.println("4 - Return a Book :");
            System.out.println("5 - Display All Books :");
            System.out.println("6 - View All Transactions :");
            System.out.println("7 - Show Total Books and Users :");
            System.out.println("8 - Exit :");
            
            selection = input.nextInt();
            input.nextLine(); 

            switch (selection) {
                case 1:                                  // If user writes 1 , show the book adding steps.
                    System.out.print("Enter Book Title: ");
                    String title = input.nextLine();
                    System.out.print("Enter Author: ");
                    String author = input.nextLine();
                    System.out.print("Enter Total Copies: ");
                    int totalCopies = input.nextInt();
                    input.nextLine();   // To clear the buffer after reading the integer input.
                    Book newBook = new Book(title, author, totalCopies);  // Create a new book object with the user input.
                    library.addBook(newBook); // Add the new book object to the library.
                    break;

                case 2:                                 // If user writes 2 , show the registing steps.
                    System.out.print("Enter User Name: ");
                    String userName = input.nextLine();
                    System.out.print("Enter User Email: ");
                    String email = input.nextLine();
                    library.registerUser(userName, email);
                    break;

                case 3:                                  // If user writes 3 , show the borrowing books steps.
                    System.out.print("Enter User Email: ");
                    String borrowingEmail = input.nextLine();
                    System.out.print("Enter Book Title: ");
                    String borrowingTitle = input.nextLine();
                    System.out.print("Enter Book Author: ");
                    String borrowingAuthor = input.nextLine();
                    library.borrowBook(borrowingEmail, borrowingTitle, borrowingAuthor);
                    break;

                case 4:                                  // If user writes 4 , show the returning books steps.
                    System.out.print("Enter User Email: ");
                    String returningEmail = input.nextLine();
                    System.out.print("Enter Book Title: ");
                    String returningTitle = input.nextLine();
                    System.out.print("Enter Book Author: ");
                    String returningAuthor = input.nextLine();
                    library.returnBook(returningEmail, returningTitle, returningAuthor);
                    break;

                case 5:                                  // If user writes 5 , display all books in the library.
                    library.displayBooks();
                    break;

                case 6:                                  // If user writes 6  , show the all transactions.
                    library.displayTransactions();
                    break;

                case 7:                                  // If user writes 7 ; show the total book and user counts in the system.
                    Library.printTotalBooksAndUsers();  
                    break;

                case 8:
                    System.out.println("Thank you for using library management system succesfully !!! ");
                    break;

                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        } while (selection != 8);  
    }
}
