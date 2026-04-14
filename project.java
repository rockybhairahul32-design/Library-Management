import java.util.Scanner;

// Book Class
class Book {
    private String title;
    private String author;
    private boolean isAvailable;

    // Constructor
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void issueBook() {
        isAvailable = false;
    }

    public void returnBook() {
        isAvailable = true;
    }

    public void display() {
        System.out.println(title + " by " + author + " - " +
                (isAvailable ? "Available" : "Issued"));
    }
}

// Library Class
class Library {
    private Book[] books;

    // Constructor
    public Library() {
        books = new Book[5];
        books[0] = new Book("Java Basics", "Author A");
        books[1] = new Book("Data Structures", "Author B");
        books[2] = new Book("OOP Concepts", "Author C");
        books[3] = new Book("Operating System", "Author D");
        books[4] = new Book("DBMS", "Author E");
    }

    // Display all books
    public void displayBooks() {
        System.out.println("\nAvailable Books:");
        for (Book b : books) {
            b.display();
        }
    }

    // Search book
    public void searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println("\nBook Found:");
                b.display();
                return;
            }
        }
        System.out.println("\nBook not found!");
    }

    // Issue book
    public void issueBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                if (b.isAvailable()) {
                    b.issueBook();
                    System.out.println("\nBook issued successfully!");
                } else {
                    System.out.println("\nBook is already issued!");
                }
                return;
            }
        }
        System.out.println("\nBook not found!");
    }

    // Return book
    public void returnBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.returnBook();
                System.out.println("\nBook returned successfully!");
                return;
            }
        }
        System.out.println("\nBook not found!");
    }
}

// Main Class
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        int choice;

        do {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Display Books");
            System.out.println("2. Search Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    lib.displayBooks();
                    break;

                case 2:
                    System.out.print("Enter book title: ");
                    String searchTitle = sc.nextLine();
                    lib.searchBook(searchTitle);
                    break;

                case 3:
                    System.out.print("Enter book title to issue: ");
                    String issueTitle = sc.nextLine();
                    lib.issueBook(issueTitle);
                    break;

                case 4:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    lib.returnBook(returnTitle);
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}