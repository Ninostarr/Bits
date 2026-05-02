package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public Author save(Author author) {
        // Guard: email uniqueness check
        if (authorRepository.findByEmail(author.getEmail()).isPresent()) {
            throw new IllegalArgumentException("An author with email '"
                    + author.getEmail() + "' already exists.");
        }
        return authorRepository.save(author);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Author> findById(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Override
    public Author update(Long id, Author updated) {
        Author existing = authorRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Author not found with id: " + id));

        // Allow same email for same author, but not if used by another
        Optional<Author> emailOwner = authorRepository.findByEmail(updated.getEmail());
        if (emailOwner.isPresent() && !emailOwner.get().getId().equals(id)) {
            throw new IllegalArgumentException("Email '" + updated.getEmail()
                    + "' is already used by another author.");
        }

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setNationality(updated.getNationality());

        return authorRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new NoSuchElementException("Author not found with id: " + id);
        }
        authorRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> findByNationality(String nationality) {
        return authorRepository.findByNationality(nationality);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> searchByName(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> findAuthorsWithBooks() {
        return authorRepository.findAuthorsWithBooks();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean emailExists(String email, Long excludeId) {
        Optional<Author> found = authorRepository.findByEmail(email);
        if (found.isEmpty()) return false;
        return !found.get().getId().equals(excludeId);
    }
}
