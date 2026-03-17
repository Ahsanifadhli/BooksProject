import java.util.List;

public interface LibraryModel {
    List<Book> getAllBooks();

    boolean checkAvailability(String id);

    void Peminjaman(String title, String username);
}