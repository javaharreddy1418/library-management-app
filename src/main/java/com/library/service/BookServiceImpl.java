package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book save(Book book) {
        // Guard: ISBN uniqueness check before hitting DB constraint
        if (book.getIsbn() != null && !book.getIsbn().isBlank()) {
            bookRepository.findByIsbn(book.getIsbn()).ifPresent(existing -> {
                throw new DataIntegrityViolationException(
                        "A book with ISBN " + book.getIsbn() + " already exists.");
            });
        }
        return bookRepository.save(book);
    }

    @Override
    public Book update(Long id, Book updated) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + id));

        // ISBN uniqueness check (allow same book to keep its own ISBN)
        if (updated.getIsbn() != null && !updated.getIsbn().isBlank()) {
            bookRepository.findByIsbn(updated.getIsbn()).ifPresent(other -> {
                if (!other.getId().equals(id)) {
                    throw new DataIntegrityViolationException(
                            "ISBN " + updated.getIsbn() + " is already used by another book.");
                }
            });
        }

        // Resolve author
        Author author = authorRepository.findById(updated.getAuthor().getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Author not found with id: " + updated.getAuthor().getId()));

        existing.setTitle(updated.getTitle());
        existing.setGenre(updated.getGenre());
        existing.setPublishedYear(updated.getPublishedYear());
        existing.setIsbn(updated.getIsbn());
        existing.setAuthor(author);
        return bookRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new EntityNotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> findAllBooksWithAuthors() {
        return bookRepository.findAllBooksWithAuthors();
    }
}
