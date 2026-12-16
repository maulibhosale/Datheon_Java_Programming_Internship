import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {

    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private Scanner sc;

    public LibrarySystem() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        sc = new Scanner(System.in);
    }

    // Read an integer safely
    public int readInteger(String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                int number = sc.nextInt();
                sc.nextLine();
                return number;
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }
        }
    }

    // Add a new book
    public void addBook() {

        int id = readInteger("Enter Book ID: ");

        if (id <= 0) {
            System.out.println("Book ID must be positive!");
            return;
        }

        if (findBook(id) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        if (title.trim().isEmpty() || author.trim().isEmpty()) {
            System.out.println("Title and author cannot be empty!");
            return;
        }

        Book book = new Book(id, title, author);
        books.add(book);

        System.out.println("Book added successfully!");
    }

    // Register a new member
    public void registerMember() {

        int id = readInteger("Enter Member ID: ");

        if (id <= 0) {
            System.out.println("Member ID must be positive!");
            return;
        }

        if (findMember(id) != null) {
            System.out.println("Member ID already exists!");
            return;
        }

        System.out.print("Enter Member Name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Member name cannot be empty!");
            return;
        }

        Member member = new Member(id, name);
        members.add(member);

        System.out.println("Member registered successfully!");
    }

    // Find a book using its ID
    public Book findBook(int id) {

        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).getBookId() == id) {
                return books.get(i);
            }
        }

        return null;
    }

    // Find a member using their ID
    public Member findMember(int id) {

        for (int i = 0; i < members.size(); i++) {

            if (members.get(i).getMemberId() == id) {
                return members.get(i);
            }
        }

        return null;
    }

    // Display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (int i = 0; i < books.size(); i++) {
            books.get(i).displayBook();
        }
    }

    // Search for a book
    public void searchBook() {

        int id = readInteger("Enter Book ID: ");

        Book book = findBook(id);

        if (book != null) {
            book.displayBook();
        } else {
            System.out.println("Book not found!");
        }
    }

    // Issue a book
    public void issueBook() {

        int bookId = readInteger("Enter Book ID: ");
        int memberId = readInteger("Enter Member ID: ");

        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Book is already issued!");
            return;
        }

        book.issueBook(memberId);

        System.out.println("Book issued successfully to " + member.getName());
        System.out.println("Issue Date: " + book.getIssueDate());
    }

    // Return a book
    public void returnBook() {

        int bookId = readInteger("Enter Book ID: ");

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isIssued()) {
            System.out.println("This book has not been issued.");
            return;
        }

        book.returnBook();

        System.out.println("Book returned successfully!");
        System.out.println("Return Date: " + book.getReturnDate());
    }

    // Display all members
    public void displayMembers() {

        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (int i = 0; i < members.size(); i++) {
            members.get(i).displayMember();
        }
    }

    // Main menu
    public void start() {

        int choice;

        do {
            System.out.println("\n===== DIGITAL LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Search Book");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Display All Members");
            System.out.println("8. Exit");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    registerMember();
                    break;

                case 3:
                    displayBooks();
                    break;

                case 4:
                    searchBook();
                    break;

                case 5:
                    issueBook();
                    break;

                case 6:
                    returnBook();
                    break;

                case 7:
                    displayMembers();
                    break;

                case 8:
                    System.out.println("Thank you for using the Library System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        sc.close();
    }

    public static void main(String[] args) {

        LibrarySystem library = new LibrarySystem();

        library.start();
    }
}
