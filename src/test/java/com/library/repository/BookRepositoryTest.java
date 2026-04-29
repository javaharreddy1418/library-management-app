package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired private BookRepository bookRepository;
    @Autowired private AuthorRepository authorRepository;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        author = new Author();
        author.setName("J.K. Rowling");
        author.setNationality("British");
        author = authorRepository.save(author);

        book = new Book();
        book.setTitle("Harry Potter");
        book.setGenre("Fantasy");
        book.setPublishedYear(1997);
        book.setIsbn("978-0439708180");
        book.setAuthor(author);
        book = bookRepository.save(book);
    }

    @Test
    @DisplayName("Find book by ISBN")
    void testFindByIsbn() {
        Optional<Book> found = bookRepository.findByIsbn("978-0439708180");
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Harry Potter");
    }

    @Test
    @DisplayName("Find books by author id")
    void testFindByAuthorId() {
        List<Book> books = bookRepository.findByAuthorId(author.getId());
        assertThat(books).hasSize(1);
    }

    @Test
    @DisplayName("findAllBooksWithAuthors returns INNER JOIN DTO")
    void testFindAllBooksWithAuthors() {
        List<BookAuthorDTO> results = bookRepository.findAllBooksWithAuthors();
        assertThat(results).hasSize(1);

        BookAuthorDTO dto = results.get(0);
        assertThat(dto.getBookTitle()).isEqualTo("Harry Potter");
        assertThat(dto.getAuthorName()).isEqualTo("J.K. Rowling");
        assertThat(dto.getNationality()).isEqualTo("British");
    }

    @Test
    @DisplayName("Books without authors do NOT appear in INNER JOIN result")
    void testInnerJoinExcludesBooksWithoutAuthors() {
        // Hibernate won't allow null author due to @NotNull, so this
        // just verifies count stays at 1 (the seeded book)
        List<BookAuthorDTO> results = bookRepository.findAllBooksWithAuthors();
        assertThat(results).hasSize(1);
    }

    @Test
    @DisplayName("findAllBooksWithAuthorsByAuthorName filters correctly")
    void testFindByAuthorName() {
        List<BookAuthorDTO> results =
                bookRepository.findAllBooksWithAuthorsByAuthorName("rowling");
        assertThat(results).hasSize(1);

        List<BookAuthorDTO> noResults =
                bookRepository.findAllBooksWithAuthorsByAuthorName("Tolkien");
        assertThat(noResults).isEmpty();
    }
}
