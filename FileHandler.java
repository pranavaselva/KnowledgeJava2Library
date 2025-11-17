import java.io.*;
import java.util.Map;

public class FileHandler {
    private static final String FILE_NAME = "libraryData.txt";

    // Save books to a file
    public void saveBooks(Map<Integer, Book> books) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(books);
        }
    }

    // Load books from a file
    @SuppressWarnings("unchecked")
    public Map<Integer, Book> loadBooks() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (Map<Integer, Book>) ois.readObject();
        }
    }
}
