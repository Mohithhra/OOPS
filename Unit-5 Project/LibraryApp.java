import java.util.ArrayList;
import java.util.Iterator;

class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void display() {
        System.out.println("Title: " + title + ", Author: " + author + ", ISBN: " + isbn);
    }
}

class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.getTitle() + " added to library.");
    }

    public void removeBook(String isbn) {
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            Book b = it.next();
            if (b.getIsbn().equals(isbn)) {
                it.remove();
                System.out.println(b.getTitle() + " removed from library.");
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }
        System.out.println("\nBooks in Library:");
        for (Book b : books) {
            b.display();
        }
    }
}

public class LibraryApp {
    public static void main(String[] args) {
        Library lib = new Library();

        Book b1 = new Book("Java Programming", "James Gosling", "ISBN001");
        Book b2 = new Book("Data Structures", "Mark Allen", "ISBN002");
        Book b3 = new Book("Algorithms", "Robert Sedgewick", "ISBN003");

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        lib.displayBooks();

        lib.removeBook("ISBN002");

        lib.displayBooks();
    }
}