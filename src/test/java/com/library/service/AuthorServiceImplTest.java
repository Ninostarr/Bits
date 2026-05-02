package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Pure unit tests for AuthorServiceImpl using Mockito.
 * No Spring context is loaded – only mocks.
 */
@ExtendWith(MockitoExtension.class)
class AuthorServiceImplTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "orwell@test.com", "British");
        author.setId(1L);
    }

    // ---- save ----
    @Test
    @DisplayName("save: persists author when email is unique")
    void save_uniqueEmail_savesAuthor() {
        when(authorRepository.findByEmail("orwell@test.com")).thenReturn(Optional.empty());
        when(authorRepository.save(author)).thenReturn(author);

        Author result = authorService.save(author);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("George Orwell");
        verify(authorRepository, times(1)).save(author);
    }

    @Test
    @DisplayName("save: throws IllegalArgumentException when email is duplicate")
    void save_duplicateEmail_throwsException() {
        when(authorRepository.findByEmail("orwell@test.com")).thenReturn(Optional.of(author));

        assertThatThrownBy(() -> authorService.save(author))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already exists");

        verify(authorRepository, never()).save(any());
    }

    // ---- findAll ----
    @Test
    @DisplayName("findAll: returns list from repository")
    void findAll_returnsList() {
        when(authorRepository.findAll()).thenReturn(List.of(author));

        List<Author> result = authorService.findAll();

        assertThat(result).hasSize(1);
        verify(authorRepository, times(1)).findAll();
    }

    // ---- findById ----
    @Test
    @DisplayName("findById: returns author when found")
    void findById_found() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        Optional<Author> result = authorService.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(1L);
    }

    @Test
    @DisplayName("findById: returns empty when not found")
    void findById_notFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Author> result = authorService.findById(99L);

        assertThat(result).isEmpty();
    }

    // ---- update ----
    @Test
    @DisplayName("update: saves updated author when valid")
    void update_validData_savesAuthor() {
        Author updated = new Author("Eric Blair", "orwell@test.com", "British");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.findByEmail("orwell@test.com")).thenReturn(Optional.of(author));
        when(authorRepository.save(any(Author.class))).thenReturn(author);

        Author result = authorService.update(1L, updated);

        assertThat(result).isNotNull();
        verify(authorRepository, times(1)).save(author);
    }

    @Test
    @DisplayName("update: throws NoSuchElementException when author not found")
    void update_notFound_throwsException() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.update(99L, author))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    @DisplayName("update: throws IllegalArgumentException when new email used by another author")
    void update_emailTakenByOther_throwsException() {
        Author otherAuthor = new Author("Other", "orwell@test.com", "British");
        otherAuthor.setId(2L);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.findByEmail("orwell@test.com")).thenReturn(Optional.of(otherAuthor));

        assertThatThrownBy(() -> authorService.update(1L, author))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already used by another author");
    }

    // ---- deleteById ----
    @Test
    @DisplayName("deleteById: deletes existing author")
    void deleteById_existing_callsDelete() {
        when(authorRepository.existsById(1L)).thenReturn(true);
        doNothing().when(authorRepository).deleteById(1L);

        authorService.deleteById(1L);

        verify(authorRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("deleteById: throws exception for missing author")
    void deleteById_missing_throwsException() {
        when(authorRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> authorService.deleteById(99L))
                .isInstanceOf(NoSuchElementException.class);
    }

    // ---- emailExists ----
    @Test
    @DisplayName("emailExists: returns false when email belongs to same author")
    void emailExists_sameAuthor_returnsFalse() {
        when(authorRepository.findByEmail("orwell@test.com")).thenReturn(Optional.of(author));

        boolean result = authorService.emailExists("orwell@test.com", 1L);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("emailExists: returns true when email belongs to different author")
    void emailExists_differentAuthor_returnsTrue() {
        Author other = new Author("Other", "orwell@test.com", "X");
        other.setId(2L);
        when(authorRepository.findByEmail("orwell@test.com")).thenReturn(Optional.of(other));

        boolean result = authorService.emailExists("orwell@test.com", 1L);

        assertThat(result).isTrue();
    }
}
