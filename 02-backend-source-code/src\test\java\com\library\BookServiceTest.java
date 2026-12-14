package com.library;
import com.library.model.Book;
import com.library.repository.BookRepository;
import com.library.service.BookService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {
    @Test
    void searchBooksReturnsMatchingBooks() {
        BookRepository repo = mock(BookRepository.class);
        Book b = new Book();
        b.setTitle("Clean Code");
        when(repo.findByTitleContainingIgnoreCase("clean")).thenReturn(List.of(b));
        BookService service = new BookService(repo);
        assertEquals(1, service.searchBooks("clean").size());
    }
}
