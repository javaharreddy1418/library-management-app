package com.library.service;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> findAll();
    Optional<Book> findById(Long id);
    Book save(Book book);
    Book update(Long id, Book updated);
    void deleteById(Long id);
    List<BookAuthorDTO> findAllBooksWithAuthors();
}
