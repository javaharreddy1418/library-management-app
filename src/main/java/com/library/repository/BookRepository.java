package com.library.repository;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Find by genre
    List<Book> findByGenreIgnoreCase(String genre);

    // Find by author id
    List<Book> findByAuthorId(Long authorId);

    // Check ISBN uniqueness (exclude current book when updating)
    Optional<Book> findByIsbn(String isbn);

    /**
     * Custom INNER JOIN query between books and authors.
     * Returns a flat DTO so no lazy-loading surprises in the view layer.
     */
    @Query("""
            SELECT new com.library.entity.BookAuthorDTO(
                b.id, b.title, b.genre, b.publishedYear, b.isbn,
                a.id, a.name, a.nationality
            )
            FROM Book b
            INNER JOIN b.author a
            ORDER BY a.name, b.title
            """)
    List<BookAuthorDTO> findAllBooksWithAuthors();

    /**
     * Same join filtered by author name (case-insensitive partial match).
     */
    @Query("""
            SELECT new com.library.entity.BookAuthorDTO(
                b.id, b.title, b.genre, b.publishedYear, b.isbn,
                a.id, a.name, a.nationality
            )
            FROM Book b
            INNER JOIN b.author a
            WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :authorName, '%'))
            ORDER BY a.name, b.title
            """)
    List<BookAuthorDTO> findAllBooksWithAuthorsByAuthorName(@Param("authorName") String authorName);
}
