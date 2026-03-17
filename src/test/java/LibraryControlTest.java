// File: LibraryControlTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LibraryControlTest {

    @Mock
    private LibraryModel bookModel;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private LibraryControl control;

    private List<Book> dummyBooks;

    @BeforeEach
    void setUp() {
        // Setup data dummy
        dummyBooks = Arrays.asList(new Book("B-PAI-01", "Islamic History"));
    }

    // --- TUGAS 1: Test method untuk cek ketersediaan ---
    @Test
    void testCheckAvailability() {
        when(bookModel.checkAvailability("B-PAI-01")).thenReturn(true);

        boolean isAvailable = control.checkAvailability("B-PAI-01");

        assertTrue(isAvailable);
        verify(bookModel, times(1)).checkAvailability("B-PAI-01");
    }

    // --- TUGAS 3: Skenario 1 (Tidak sedang dipinjam) ---
    @Test
    void testBorrowBook_WhenAvailable_ShouldCallPeminjaman() {
        when(bookModel.getAllBooks()).thenReturn(dummyBooks);
        when(bookModel.checkAvailability("B-PAI-01")).thenReturn(true);

        control.borrowBook("B-PAI-01", "Ahsani");

        // Verifikasi bahwa fungsi peminjaman buku dipanggil
        verify(bookModel, times(1)).Peminjaman("Islamic History", "Ahsani");
    }

    // --- TUGAS 3: Skenario 2 (Sedang dipinjam) ---
    @Test
    void testBorrowBook_WhenNotAvailable_ShouldNotCallPeminjaman() {
        when(bookModel.getAllBooks()).thenReturn(dummyBooks);
        // Buku sedang dipinjam (tidak tersedia)
        when(bookModel.checkAvailability("B-PAI-01")).thenReturn(false);

        control.borrowBook("B-PAI-01", "Ahsani");

        // Verifikasi bahwa fungsi peminjaman TIDAK dipanggil sama sekali
        verify(bookModel, never()).Peminjaman(anyString(), anyString());
    }

    // --- TUGAS 2: InOrder Verification ---
    @Test
    void testBorrowBook_VerifyInOrderExecution() {
        when(bookModel.getAllBooks()).thenReturn(dummyBooks);
        when(bookModel.checkAvailability("B-PAI-01")).thenReturn(true);

        control.borrowBook("B-PAI-01", "Ahsani");

        // Eksplor penggunaan fungsi InOrder
        InOrder inOrder = inOrder(bookModel, notificationService);

        // Memastikan urutan pemanggilan sesuai
        inOrder.verify(bookModel).getAllBooks();
        inOrder.verify(bookModel).Peminjaman("Islamic History", "Ahsani");
        inOrder.verify(notificationService).sendNotification("Ahsani", "Islamic History");
    }
}