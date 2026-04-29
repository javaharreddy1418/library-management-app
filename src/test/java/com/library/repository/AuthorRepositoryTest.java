package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        Author a = new Author();
        a.setName("George Orwell");
        a.setNationality("British");
        a.setBirthYear(1903);
        savedAuthor = authorRepository.save(a);
    }

    @Test
    @DisplayName("Save and find author by ID")
    void testSaveAndFindById() {
        Optional<Author> found = authorRepository.findById(savedAuthor.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("Find authors by nationality")
    void testFindByNationality() {
        List<Author> british = authorRepository.findByNationality("British");
        assertThat(british).hasSize(1);
        assertThat(british.get(0).getNationality()).isEqualTo("British");
    }

    @Test
    @DisplayName("Find by name containing (case-insensitive)")
    void testFindByNameContainingIgnoreCase() {
        List<Author> results = authorRepository.findByNameContainingIgnoreCase("orwell");
        assertThat(results).hasSize(1);
    }

    @Test
    @DisplayName("findAuthorsWithBooks returns only authors with at least one book")
    void testFindAuthorsWithBooks() {
        // Author without book – should NOT appear
        Author noBooks = new Author();
        noBooks.setName("Unknown");
        authorRepository.save(noBooks);

        // Give savedAuthor a book
        Book b = new Book();
        b.setTitle("1984");
        b.setAuthor(savedAuthor);
        bookRepository.save(b);

        List<Author> withBooks = authorRepository.findAuthorsWithBooks();
        assertThat(withBooks).hasSize(1);
        assertThat(withBooks.get(0).getName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("Delete author removes them from DB")
    void testDeleteAuthor() {
        authorRepository.deleteById(savedAuthor.getId());
        assertThat(authorRepository.findById(savedAuthor.getId())).isEmpty();
    }
}
