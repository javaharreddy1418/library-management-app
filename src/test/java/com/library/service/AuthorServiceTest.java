package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock private AuthorRepository authorRepository;

    @InjectMocks private AuthorServiceImpl authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author();
        author.setId(1L);
        author.setName("Jane Austen");
        author.setNationality("British");
        author.setBirthYear(1775);
    }

    @Test
    @DisplayName("findAll() returns all authors")
    void testFindAll() {
        when(authorRepository.findAll()).thenReturn(List.of(author));
        List<Author> result = authorService.findAll();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Jane Austen");
    }

    @Test
    @DisplayName("save() persists author")
    void testSave() {
        when(authorRepository.save(any(Author.class))).thenReturn(author);
        Author saved = authorService.save(author);
        assertThat(saved.getId()).isEqualTo(1L);
        verify(authorRepository).save(author);
    }

    @Test
    @DisplayName("update() modifies existing author fields")
    void testUpdateSuccess() {
        Author updated = new Author();
        updated.setName("Jane A. Updated");
        updated.setNationality("English");
        updated.setBirthYear(1775);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.update(1L, updated);
        assertThat(result.getName()).isEqualTo("Jane A. Updated");
        assertThat(result.getNationality()).isEqualTo("English");
    }

    @Test
    @DisplayName("update() throws EntityNotFoundException for missing author")
    void testUpdateNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> authorService.update(99L, author))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("deleteById() calls repository when author exists")
    void testDeleteSuccess() {
        when(authorRepository.existsById(1L)).thenReturn(true);
        authorService.deleteById(1L);
        verify(authorRepository).deleteById(1L);
    }

    @Test
    @DisplayName("deleteById() throws when author does not exist")
    void testDeleteNotFound() {
        when(authorRepository.existsById(99L)).thenReturn(false);
        assertThatThrownBy(() -> authorService.deleteById(99L))
                .isInstanceOf(EntityNotFoundException.class);
    }
}
