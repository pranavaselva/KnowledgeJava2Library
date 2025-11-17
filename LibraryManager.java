import java.io.IOException;
import java.util.Scanner;

public class LibraryManager {
    private Library library = new Library();
    private FileHandler fileHandler = new FileHandler();

    // Load books from file
    public void loadLibraryData() {
        try {
            library = new Library();
            library.getBooks().putAll(fileHandler.loadBooks());
            System.out.println("Library data loaded successfully.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load library data: " + e.getMessage());
        }
    }

    // Save books to file
    public void saveLibraryData() {
        try {
            fileHandler.saveBooks(library.getBooks());
            System.out.println("Library data saved successfully.");
        } catch (IOException e) {
            System.out.println("Failed to save library data: " + e.getMessage());
        }
    }

    // Search books by title
    public void searchBooksByTitle(String title) {
        library.getBooks().values().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .forEach(System.out::println);
    }

    // Search books by author
    public void searchBooksByAuthor(String author) {
        library.getBooks().values().stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .forEach(System.out::println);
    }

    // Display available books
    public void displayAvailableBooks() {
        library.getBooks().values().stream()
                .filter(book -> library.isAvailable(book.getId()))
                .forEach(System.out::println);
    }

    // Menu for library management
    public void showMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Check Book Availability");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Search Books by Title");
            System.out.println("7. Search Books by Author");
            System.out.println("8. Display Available Books");
            System.out.println("9. Save and Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Clear the buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // Clear the buffer
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Book Author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = scanner.nextInt();
                    if (library.deleteBook(deleteId)) {
                        System.out.println("Book deleted successfully.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to check availability: ");
                    int checkId = scanner.nextInt();
                    System.out.println(library.isAvailable(checkId) ? "Book is available." : "Book is not available.");
                    break;

                case 4:
                    System.out.print("Enter Book ID to borrow: ");
                    int borrowId = scanner.nextInt();
                    scanner.nextLine(); // Clear the buffer
                    System.out.print("Enter your name: ");
                    String userName = scanner.nextLine();
                    if (library.borrowBook(borrowId, userName)) {
                        System.out.println("Book borrowed successfully.");
                    } else {
                        System.out.println("Book is not available.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = scanner.nextInt();
                    if (library.returnBook(returnId)) {
                        System.out.println("Book returned successfully.");
                    } else {
                        System.out.println("Book was not borrowed.");
                    }
                    break;

                case 6:
                    System.out.print("Enter title to search: ");
                    String searchTitle = scanner.nextLine();
                    searchBooksByTitle(searchTitle);
                    break;

                case 7:
                    System.out.print("Enter author to search: ");
                    String searchAuthor = scanner.nextLine();
                    searchBooksByAuthor(searchAuthor);
                    break;

                case 8:
                    System.out.println("Available books:");
                    displayAvailableBooks();
                    break;

                case 9:
                    saveLibraryData();
                    System.out.println("Exiting. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 9);
        scanner.close();
    }

    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        manager.loadLibraryData();
        manager.showMenu();
    }
}
