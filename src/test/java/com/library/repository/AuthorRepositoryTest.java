package com.library.repository;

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
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * DataJpaTest spins up an embedded H2 database and tests repository layer only.
 *
 * IMPORTANT: The CommandLineRunner in LibraryApplication seeds 10 authors + 10 books
 * before each test class runs. We must wipe the DB in @BeforeEach so every test
 * starts with only the data it creates, giving predictable counts.
 */
@DataJpaTest
@ActiveProfiles("test")
class AuthorRepositoryTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private AuthorRepository authorRepository;

    // Needed so we can delete books first (FK constraint) before deleting authors
    @Autowired
    private BookRepository bookRepository;

    private Author author1;
    private Author author2;

    @BeforeEach
    void setUp() {
        // Wipe all seeded + leftover data before each test
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        em.flush();
        em.clear();

        author1 = em.persist(new Author("George Orwell",  "orwell@test.com",  "British"));
        author2 = em.persist(new Author("Mark Twain",     "twain@test.com",   "American"));
        em.flush();
    }

    // ---- findByEmail ----
    @Test
    @DisplayName("findByEmail returns author when email exists")
    void findByEmail_exists_returnsAuthor() {
        Optional<Author> found = authorRepository.findByEmail("orwell@test.com");
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("findByEmail returns empty when email does not exist")
    void findByEmail_notExists_returnsEmpty() {
        Optional<Author> found = authorRepository.findByEmail("nobody@test.com");
        assertThat(found).isEmpty();
    }

    // ---- findByNationality ----
    @Test
    @DisplayName("findByNationality returns matching authors")
    void findByNationality_returnsList() {
        List<Author> british = authorRepository.findByNationality("British");
        assertThat(british).hasSize(1);
        assertThat(british.get(0).getName()).isEqualTo("George Orwell");
    }

    // ---- findByNameContainingIgnoreCase ----
    @Test
    @DisplayName("findByNameContainingIgnoreCase is case-insensitive")
    void searchByName_caseInsensitive() {
        List<Author> results = authorRepository.findByNameContainingIgnoreCase("ORWELL");
        assertThat(results).hasSize(1);
    }

    // ---- findAuthorsWithBooks (INNER JOIN) ----
    @Test
    @DisplayName("findAuthorsWithBooks returns only authors with books")
    void findAuthorsWithBooks_returnsOnlyAuthorsWithBooks() {
        // author1 gets a book; author2 does not
        Book b = new Book("1984", "Dystopian", 1949, author1);
        em.persist(b);
        em.flush();

        List<Author> result = authorRepository.findAuthorsWithBooks();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("George Orwell");
    }

    // ---- save & findById ----
    @Test
    @DisplayName("save persists an author and findById retrieves it")
    void save_and_findById() {
        Author newAuthor = new Author("Toni Morrison", "morrison@test.com", "American");
        Author saved     = authorRepository.save(newAuthor);

        Optional<Author> found = authorRepository.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("morrison@test.com");
    }

    // ---- delete ----
    @Test
    @DisplayName("deleteById removes author from database")
    void deleteById_removesAuthor() {
        authorRepository.deleteById(author1.getId());
        Optional<Author> found = authorRepository.findById(author1.getId());
        assertThat(found).isEmpty();
    }

    // ---- findAll ----
    @Test
    @DisplayName("findAll returns all persisted authors")
    void findAll_returnsAll() {
        List<Author> all = authorRepository.findAll();
        assertThat(all).hasSizeGreaterThanOrEqualTo(2);
    }
}
