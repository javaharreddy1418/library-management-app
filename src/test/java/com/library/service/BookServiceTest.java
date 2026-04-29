package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock private BookRepository bookRepository;
    @Mock private AuthorRepository authorRepository;

    @InjectMocks private BookServiceImpl bookService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author();
        author.setId(1L);
        author.setName("George Orwell");

        book = new Book();
        book.setId(10L);
        book.setTitle("1984");
        book.setIsbn("978-0451524935");
        book.setAuthor(author);
    }

    // ── save ───────────────────────────────────────────────────────────────

    @Test
    @DisplayName("save() persists a new book when ISBN is unique")
    void testSaveSuccess() {
        when(bookRepository.findByIsbn(anyString())).thenReturn(Optional.empty());
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book saved = bookService.save(book);

        assertThat(saved).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("1984");
        verify(bookRepository).save(book);
    }

    @Test
    @DisplayName("save() throws DataIntegrityViolationException for duplicate ISBN")
    void testSaveDuplicateIsbn() {
        when(bookRepository.findByIsbn("978-0451524935")).thenReturn(Optional.of(new Book()));

        assertThatThrownBy(() -> bookService.save(book))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("978-0451524935");
    }

    // ── findById ───────────────────────────────────────────────────────────

    @Test
    @DisplayName("findById() returns Optional with book when found")
    void testFindByIdFound() {
        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        assertThat(bookService.findById(10L)).contains(book);
    }

    @Test
    @DisplayName("findById() returns empty Optional when not found")
    void testFindByIdNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        assertThat(bookService.findById(99L)).isEmpty();
    }

    // ── update ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("update() throws EntityNotFoundException for missing book")
    void testUpdateMissingBook() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.update(99L, book))
                .isInstanceOf(EntityNotFoundException.class);
    }

    @Test
    @DisplayName("update() succeeds and returns updated book")
    void testUpdateSuccess() {
        Book updated = new Book();
        updated.setTitle("Animal Farm");
        updated.setIsbn("978-0451526342");
        updated.setAuthor(author);

        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        when(bookRepository.findByIsbn("978-0451526342")).thenReturn(Optional.empty());
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Book result = bookService.update(10L, updated);
        assertThat(result.getTitle()).isEqualTo("Animal Farm");
    }

    // ── delete ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("deleteById() throws EntityNotFoundException for missing book")
    void testDeleteMissingBook() {
        when(bookRepository.existsById(99L)).thenReturn(false);
        assertThatThrownBy(() -> bookService.deleteById(99L))
                .isInstanceOf(EntityNotFoundException.class);
    }

    @Test
    @DisplayName("deleteById() calls repository delete when book exists")
    void testDeleteSuccess() {
        when(bookRepository.existsById(10L)).thenReturn(true);
        bookService.deleteById(10L);
        verify(bookRepository).deleteById(10L);
    }

    // ── findAllBooksWithAuthors ────────────────────────────────────────────

    @Test
    @DisplayName("findAllBooksWithAuthors() delegates to repository")
    void testFindAllBooksWithAuthors() {
        BookAuthorDTO dto = new BookAuthorDTO(
                10L, "1984", "Dystopian", 1949, "978-0451524935",
                1L, "George Orwell", "British");

        when(bookRepository.findAllBooksWithAuthors()).thenReturn(List.of(dto));

        List<BookAuthorDTO> results = bookService.findAllBooksWithAuthors();
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getBookTitle()).isEqualTo("1984");
    }
}
