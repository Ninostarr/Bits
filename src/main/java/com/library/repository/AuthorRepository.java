package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Author entity.
 * Extends JpaRepository to inherit CRUD + pagination methods.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // ---- Derived query methods ----
    Optional<Author> findByEmail(String email);

    List<Author> findByNationality(String nationality);

    List<Author> findByNameContainingIgnoreCase(String name);

    // ---- Custom JPQL query ----
    /**
     * Returns all authors who have at least one book in the database.
     * Uses INNER JOIN to filter authors without books.
     */
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b")
    List<Author> findAuthorsWithBooks();

    /**
     * Count books per author.
     */
    @Query("SELECT a.name, COUNT(b) FROM Author a INNER JOIN a.books b GROUP BY a.id")
    List<Object[]> countBooksPerAuthor();
}
