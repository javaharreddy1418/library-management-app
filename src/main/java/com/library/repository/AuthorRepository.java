package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Find authors by nationality
    List<Author> findByNationality(String nationality);

    // Find authors whose name contains the search term (case-insensitive)
    List<Author> findByNameContainingIgnoreCase(String name);

    // Custom: authors who have at least one book
    @Query("SELECT DISTINCT a FROM Author a JOIN a.books b")
    List<Author> findAuthorsWithBooks();
}
