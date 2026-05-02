package com.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an Author in the library system.
 * One Author can have many Books (OneToMany relationship).
 */
@Entity
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be 2–100 characters")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @NotBlank(message = "Nationality is required")
    @Column(nullable = false, length = 60)
    private String nationality;

    // Cascade ALL so books are saved/deleted with author
    // mappedBy references the field name in Book.java
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Book> books = new ArrayList<>();

    // ---- Constructors ----
    public Author() {}

    public Author(String name, String email, String nationality) {
        this.name        = name;
        this.email       = email;
        this.nationality = nationality;
    }

    // ---- Getters & Setters ----
    public Long getId()                      { return id; }
    public void setId(Long id)               { this.id = id; }

    public String getName()                  { return name; }
    public void setName(String name)         { this.name = name; }

    public String getEmail()                 { return email; }
    public void setEmail(String email)       { this.email = email; }

    public String getNationality()                       { return nationality; }
    public void setNationality(String nationality)       { this.nationality = nationality; }

    public List<Book> getBooks()             { return books; }
    public void setBooks(List<Book> books)   { this.books = books; }

    @Override
    public String toString() {
        return "Author{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
