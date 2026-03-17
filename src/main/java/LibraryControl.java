import java.util.List;

public class LibraryControl {
    private LibraryModel bookModel;
    private NotificationService notificationService;

    public LibraryControl(LibraryModel bookModel, NotificationService notificationService) {
        this.bookModel = bookModel;
        this.notificationService = notificationService;
    }

    public boolean checkAvailability(String id) {
        return bookModel.checkAvailability(id);
    }

    public void borrowBook(String id, String username) {
        List<Book> books = bookModel.getAllBooks();

        Book targetBook = books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (targetBook != null && checkAvailability(id)) {
            bookModel.Peminjaman(targetBook.getTitle(), username);
            notificationService.sendNotification(username, targetBook.getTitle());
        }
    }
}