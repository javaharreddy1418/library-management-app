package com.library.service;

import com.library.entity.Author;

import java.util.List;
import java.util.Optional;

public interface AuthorService {
    List<Author> findAll();
    Optional<Author> findById(Long id);
    Author save(Author author);
    Author update(Long id, Author updated);
    void deleteById(Long id);
}
