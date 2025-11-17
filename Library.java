import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, String> borrowedBooks = new HashMap<>();

    // Add a book to the library
    public void addBook(Book book) {
        books.put(book.getId(), book);
    }

    // Delete a book from the library
    public boolean deleteBook(int bookId) {
        if (books.containsKey(bookId)) {
            books.remove(bookId);
            return true;
        }
        return false;
    }

    // Check availability of a book
    public boolean isAvailable(int bookId) {
        return books.containsKey(bookId) && !borrowedBooks.containsKey(bookId);
    }

    // Borrow a book
    public boolean borrowBook(int bookId, String userName) {
        if (isAvailable(bookId)) {
            borrowedBooks.put(bookId, userName);
            return true;
        }
        return false;
    }

    // Return a book
    public boolean returnBook(int bookId) {
        if (borrowedBooks.containsKey(bookId)) {
            borrowedBooks.remove(bookId);
            return true;
        }
        return false;
    }

    // Getter for books
    public Map<Integer, Book> getBooks() {
        return books;
    }
}
