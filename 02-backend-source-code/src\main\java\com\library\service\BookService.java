package com.library.service;
import com.library.model.Book;
import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BookService {
    private final BookRepository repo;
    private final Map<String, Book> isbnIndex = new HashMap<>();
    private final TreeMap<String, List<Book>> titleIndex = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public BookService(BookRepository repo) { this.repo = repo; }

    public List<Book> searchBooks(String query) {
        if (query == null || query.isBlank()) return repo.findAll();
        if (isbnIndex.containsKey(query)) return List.of(isbnIndex.get(query));
        return repo.findByTitleContainingIgnoreCase(query);
    }

    public Book addBook(Book book) {
        Book saved = repo.save(book);
        isbnIndex.put(saved.getIsbn(), saved);
        titleIndex.computeIfAbsent(saved.getTitle(), k -> new ArrayList<>()).add(saved);
        return saved;
    }
}
