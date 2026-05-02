package com.library.dto;

/**
 * Data Transfer Object returned by the custom INNER JOIN query.
 * Holds flattened Book + Author data so JSP doesn't need to navigate lazy proxies.
 */
public class BookAuthorDTO {

    private Long   bookId;
    private String bookTitle;
    private String genre;
    private int    publishedYear;
    private Long   authorId;
    private String authorName;
    private String nationality;

    // ---- Constructor used by JPQL constructor expression ----
    public BookAuthorDTO(Long bookId, String bookTitle, String genre, int publishedYear,
                         Long authorId, String authorName, String nationality) {
        this.bookId        = bookId;
        this.bookTitle     = bookTitle;
        this.genre         = genre;
        this.publishedYear = publishedYear;
        this.authorId      = authorId;
        this.authorName    = authorName;
        this.nationality   = nationality;
    }

    // ---- Getters ----
    public Long   getBookId()        { return bookId; }
    public String getBookTitle()     { return bookTitle; }
    public String getGenre()         { return genre; }
    public int    getPublishedYear() { return publishedYear; }
    public Long   getAuthorId()      { return authorId; }
    public String getAuthorName()    { return authorName; }
    public String getNationality()   { return nationality; }

    // ---- Setters ----
    public void setBookId(Long bookId)               { this.bookId = bookId; }
    public void setBookTitle(String bookTitle)       { this.bookTitle = bookTitle; }
    public void setGenre(String genre)               { this.genre = genre; }
    public void setPublishedYear(int publishedYear)  { this.publishedYear = publishedYear; }
    public void setAuthorId(Long authorId)           { this.authorId = authorId; }
    public void setAuthorName(String authorName)     { this.authorName = authorName; }
    public void setNationality(String nationality)   { this.nationality = nationality; }
}
