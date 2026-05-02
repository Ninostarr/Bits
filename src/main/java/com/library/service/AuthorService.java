package com.library.service;

import com.library.entity.Author;
import java.util.List;
import java.util.Optional;

public interface AuthorService {
    Author        save(Author author);
    Optional<Author> findById(Long id);
    List<Author>  findAll();
    Author        update(Long id, Author updated);
    void          deleteById(Long id);
    List<Author>  findByNationality(String nationality);
    List<Author>  searchByName(String name);
    List<Author>  findAuthorsWithBooks();
    boolean       emailExists(String email, Long excludeId);
}
