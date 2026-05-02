package com.library.service;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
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

@ExtendWith(MockitoExtension.class)
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Author author;
    private Book   book;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "orwell@test.com", "British");
        author.setId(1L);

        book = new Book("1984", "Dystopian", 1949, author);
        book.setId(10L);
    }

    // ---- save ----
    @Test
    @DisplayName("save: persists book when author exists")
    void save_validAuthor_savesBook() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(book)).thenReturn(book);

        Book result = bookService.save(book);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("1984");
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    @DisplayName("save: throws IllegalArgumentException when no author provided")
    void save_noAuthor_throwsException() {
        Book bookWithoutAuthor = new Book("Orphan", "Fiction", 2000, null);

        assertThatThrownBy(() -> bookService.save(bookWithoutAuthor))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("valid author");
    }

    @Test
    @DisplayName("save: throws NoSuchElementException when author id not found")
    void save_authorNotFound_throwsException() {
        Author ghost = new Author();
        ghost.setId(99L);
        Book b = new Book("Ghost Book", "Fiction", 2000, ghost);

        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.save(b))
                .isInstanceOf(NoSuchElementException.class);
    }

    // ---- findAll ----
    @Test
    @DisplayName("findAll: returns list of books")
    void findAll_returnsList() {
        when(bookRepository.findAll()).thenReturn(List.of(book));

        List<Book> result = bookService.findAll();

        assertThat(result).hasSize(1);
    }

    // ---- findById ----
    @Test
    @DisplayName("findById: returns book when present")
    void findById_found() {
        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));

        Optional<Book> result = bookService.findById(10L);

        assertThat(result).isPresent();
    }

    // ---- update ----
    @Test
    @DisplayName("update: saves updated book when valid")
    void update_validData_updatesBook() {
        Book updated = new Book("Nineteen Eighty-Four", "Dystopian", 1949, author);

        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book result = bookService.update(10L, updated);

        assertThat(result).isNotNull();
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    @DisplayName("update: throws when book not found")
    void update_notFound_throwsException() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.update(99L, book))
                .isInstanceOf(NoSuchElementException.class);
    }

    // ---- deleteById ----
    @Test
    @DisplayName("deleteById: deletes existing book")
    void deleteById_existing() {
        when(bookRepository.existsById(10L)).thenReturn(true);
        doNothing().when(bookRepository).deleteById(10L);

        bookService.deleteById(10L);

        verify(bookRepository, times(1)).deleteById(10L);
    }

    @Test
    @DisplayName("deleteById: throws when book not found")
    void deleteById_missing_throwsException() {
        when(bookRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> bookService.deleteById(99L))
                .isInstanceOf(NoSuchElementException.class);
    }

    // ---- findAllWithAuthorDetails (INNER JOIN) ----
    @Test
    @DisplayName("findAllWithAuthorDetails: returns DTOs from repository")
    void findAllWithAuthorDetails_returnsDTOs() {
        BookAuthorDTO dto = new BookAuthorDTO(10L, "1984", "Dystopian", 1949,
                1L, "George Orwell", "British");
        when(bookRepository.findAllBooksWithAuthorDetails()).thenReturn(List.of(dto));

        List<BookAuthorDTO> result = bookService.findAllWithAuthorDetails();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAuthorName()).isEqualTo("George Orwell");
    }

    // ---- search ----
    @Test
    @DisplayName("search: delegates to repository when keyword is provided")
    void search_withKeyword_delegates() {
        when(bookRepository.searchBooksOrAuthors("orwell")).thenReturn(List.of());

        bookService.search("orwell");

        verify(bookRepository, times(1)).searchBooksOrAuthors("orwell");
    }

    @Test
    @DisplayName("search: returns all books when keyword is blank")
    void search_blankKeyword_returnsAll() {
        when(bookRepository.findAllBooksWithAuthorDetails()).thenReturn(List.of());

        bookService.search("  ");

        verify(bookRepository, times(1)).findAllBooksWithAuthorDetails();
    }
}
