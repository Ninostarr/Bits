package com.library.service;

import com.library.dto.BookAuthorDTO;
import com.library.entity.Book;
import java.util.List;
import java.util.Optional;

public interface BookService {
    Book             save(Book book);
    Optional<Book>   findById(Long id);
    List<Book>       findAll();
    Book             update(Long id, Book updated);
    void             deleteById(Long id);
    List<Book>       findByGenre(String genre);
    List<Book>       findByAuthorId(Long authorId);
    List<BookAuthorDTO> findAllWithAuthorDetails();
    List<BookAuthorDTO> search(String keyword);
}
