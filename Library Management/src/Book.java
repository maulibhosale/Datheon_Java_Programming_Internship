import java.time.LocalDate;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private boolean issued;

    private int issuedToMemberId;
    private LocalDate issueDate;
    private LocalDate returnDate;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
        this.issuedToMemberId = 0;
        this.issueDate = null;
        this.returnDate = null;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public int getIssuedToMemberId() {
        return issuedToMemberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    // Issue a book to a member
    public void issueBook(int memberId) {
        issued = true;
        issuedToMemberId = memberId;
        issueDate = LocalDate.now();
        returnDate = null;
    }

    // Return an issued book
    public void returnBook() {
        issued = false;
        returnDate = LocalDate.now();
        issuedToMemberId = 0;
    }

    // Display book details
    public void displayBook() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);

        if (issued) {
            System.out.println("Status: Issued");
            System.out.println("Issued To Member ID: " + issuedToMemberId);
            System.out.println("Issue Date: " + issueDate);
        } else {
            System.out.println("Status: Available");

            if (returnDate != null) {
                System.out.println("Last Return Date: " + returnDate);
            }
        }

        System.out.println("------------------------");
    }
}
