
import java.util.ArrayList;

class Book {
    private int bookId;
    private String bookName;
    private boolean available;

    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.available = true;
    }

    int getBookId() {
        return bookId;
    }

    String getBookName() {
        return bookName;
    }

    boolean isAvailable() {
        return available;
    }

    void setAvailable(boolean available) {
        this.available = available;
    }
}

class Member {
    private int memberId;
    private String memberName;

    Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    String getMemberName() {
        return memberName;
    }

    void borrowBook(Book book) {
        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(memberName + " borrowed " +
                               book.getBookName());
        } else {
            System.out.println("Book is already issued!");
        }
    }

    void returnBook(Book book) {
        if (!book.isAvailable()) {
            book.setAvailable(true);
            System.out.println(memberName + " returned " +
                               book.getBookName());
        } else {
            System.out.println("Book was not issued!");
        }
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
    }

    void displayBooks() {
        for (Book book : books) {
            System.out.println(
                book.getBookName() + " - " +
                (book.isAvailable() ? "Available" : "Issued")
            );
        }
    }
}

public class Main6 {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book(1, "Java Programming");
        Book b2 = new Book(2, "Python Programming");

        Member m1 = new Member(101, "Rahul");

        library.addBook(b1);
        library.addBook(b2);

        m1.borrowBook(b1);
        m1.borrowBook(b1);

        m1.returnBook(b1);

        System.out.println("\nLibrary Book Status:");
        library.displayBooks();
    }
}
