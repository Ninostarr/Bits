package com.library.repository;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Book entity.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // ---- Derived query methods ----
    List<Book> findByGenre(String genre);

    List<Book> findByPublishedYearBetween(int startYear, int endYear);

    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findByAuthorId(Long authorId);

    // ---- Custom INNER JOIN query (returns DTO) ----
    /**
     * Performs an INNER JOIN between Book and Author and returns a flat DTO.
     * Only books that have a matched author are returned.
     */
    @Query("""
           SELECT new com.library.dto.BookAuthorDTO(
               b.id, b.title, b.genre, b.publishedYear,
               a.id, a.name, a.nationality)
           FROM Book b
           INNER JOIN b.author a
           ORDER BY a.name, b.title
           """)
    List<BookAuthorDTO> findAllBooksWithAuthorDetails();

    /**
     * Search books by title AND author name (INNER JOIN).
     */
    @Query("""
           SELECT new com.library.dto.BookAuthorDTO(
               b.id, b.title, b.genre, b.publishedYear,
               a.id, a.name, a.nationality)
           FROM Book b
           INNER JOIN b.author a
           WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
              OR LOWER(a.name)  LIKE LOWER(CONCAT('%', :keyword, '%'))
           """)
    List<BookAuthorDTO> searchBooksOrAuthors(@Param("keyword") String keyword);
}
