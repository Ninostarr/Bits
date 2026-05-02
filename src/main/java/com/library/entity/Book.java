package com.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Represents a Book in the library system.
 * ManyToOne relationship: many Books belong to one Author.
 */
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 200, message = "Title must be 1–200 characters")
    @Column(nullable = false, length = 200)
    private String title;

    @NotBlank(message = "Genre is required")
    @Column(nullable = false, length = 100)
    private String genre;

    @Min(value = 1000, message = "Published year must be after 1000")
    @Max(value = 2100, message = "Published year seems too far in the future")
    @Column(name = "published_year", nullable = false)
    private int publishedYear;

    // ManyToOne: many books belong to one author
    // LAZY fetch to avoid N+1 queries
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    // ---- Constructors ----
    public Book() {}

    public Book(String title, String genre, int publishedYear, Author author) {
        this.title         = title;
        this.genre         = genre;
        this.publishedYear = publishedYear;
        this.author        = author;
    }

    // ---- Getters & Setters ----
    public Long getId()                          { return id; }
    public void setId(Long id)                   { this.id = id; }

    public String getTitle()                     { return title; }
    public void setTitle(String title)           { this.title = title; }

    public String getGenre()                     { return genre; }
    public void setGenre(String genre)           { this.genre = genre; }

    public int getPublishedYear()                { return publishedYear; }
    public void setPublishedYear(int year)       { this.publishedYear = year; }

    public Author getAuthor()                    { return author; }
    public void setAuthor(Author author)         { this.author = author; }

    @Override
    public String toString() {
        return "Book{id=" + id + ", title='" + title + "', genre='" + genre + "', year=" + publishedYear + "}";
    }
}
