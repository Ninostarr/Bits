package com.library.repository;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * IMPORTANT: The CommandLineRunner in LibraryApplication seeds 10 authors + 10 books
 * before each test class. We wipe the DB in @BeforeEach so every test starts with
 * only the data it creates, giving reliable, predictable counts.
 */
@DataJpaTest
@ActiveProfiles("test")
class BookRepositoryTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private BookRepository bookRepository;

    // Needed to delete authors after wiping books (FK constraint order)
    @Autowired
    private AuthorRepository authorRepository;

    private Author author;
    private Book   book1;
    private Book   book2;

    @BeforeEach
    void setUp() {
        // Wipe all seeded + leftover data so each test has a predictable count
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        em.flush();
        em.clear();

        author = em.persist(new Author("George Orwell", "orwell@test.com", "British"));
        book1  = em.persist(new Book("1984",        "Dystopian",       1949, author));
        book2  = em.persist(new Book("Animal Farm", "Political Satire", 1945, author));
        em.flush();
    }

    // ---- findByGenre ----
    @Test
    @DisplayName("findByGenre returns matching books")
    void findByGenre_returnsMatches() {
        List<Book> results = bookRepository.findByGenre("Dystopian");
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getTitle()).isEqualTo("1984");
    }

    // ---- findByTitleContainingIgnoreCase ----
    @Test
    @DisplayName("title search is case-insensitive")
    void findByTitleContaining_caseInsensitive() {
        List<Book> results = bookRepository.findByTitleContainingIgnoreCase("animal");
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getTitle()).isEqualTo("Animal Farm");
    }

    // ---- findByAuthorId ----
    @Test
    @DisplayName("findByAuthorId returns all books for the given author")
    void findByAuthorId_returnsBooksForAuthor() {
        List<Book> books = bookRepository.findByAuthorId(author.getId());
        assertThat(books).hasSize(2);
    }

    // ---- findByPublishedYearBetween ----
    @Test
    @DisplayName("findByPublishedYearBetween filters correctly")
    void findByPublishedYearBetween_returnsInRange() {
        List<Book> books = bookRepository.findByPublishedYearBetween(1944, 1950);
        assertThat(books).hasSize(2);
    }

    // ---- findAllBooksWithAuthorDetails (INNER JOIN DTO) ----
    @Test
    @DisplayName("findAllBooksWithAuthorDetails returns DTO with author info")
    void findAllBooksWithAuthorDetails_returnsDTOs() {
        List<BookAuthorDTO> dtos = bookRepository.findAllBooksWithAuthorDetails();
        assertThat(dtos).hasSize(2);

        BookAuthorDTO dto = dtos.get(0);
        assertThat(dto.getAuthorName()).isEqualTo("George Orwell");
        assertThat(dto.getNationality()).isEqualTo("British");
    }

    // ---- searchBooksOrAuthors ----
    @Test
    @DisplayName("search by author name returns matching books")
    void searchBooksOrAuthors_byAuthorName() {
        List<BookAuthorDTO> results = bookRepository.searchBooksOrAuthors("orwell");
        assertThat(results).hasSize(2);
    }

    @Test
    @DisplayName("search by title returns matching books")
    void searchBooksOrAuthors_byTitle() {
        List<BookAuthorDTO> results = bookRepository.searchBooksOrAuthors("1984");
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getBookTitle()).isEqualTo("1984");
    }

    // ---- save ----
    @Test
    @DisplayName("save persists a new book")
    void save_persistsBook() {
        Book newBook = new Book("Homage to Catalonia", "Non-Fiction", 1938, author);
        Book saved   = bookRepository.save(newBook);
        assertThat(saved.getId()).isNotNull();
    }

    // ---- deleteById ----
    @Test
    @DisplayName("deleteById removes the book")
    void deleteById_removesBook() {
        bookRepository.deleteById(book1.getId());
        assertThat(bookRepository.findById(book1.getId())).isEmpty();
    }
}
