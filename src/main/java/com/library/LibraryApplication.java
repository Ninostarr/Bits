package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.util.List;

@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }

    /**
     * Populates the database with 10 Authors and 10 Books on startup
     * (only if tables are empty to avoid duplicate data on restarts).
     */
    @Bean
    @Profile("!test")   // ← skip seeder when running tests
    public CommandLineRunner seedDatabase(AuthorRepository authorRepo, BookRepository bookRepo) {
        return args -> {
            if (authorRepo.count() == 0) {
                Author a1  = authorRepo.save(new Author("George Orwell",      "orwell@mail.com",      "British"));
                Author a2  = authorRepo.save(new Author("Jane Austen",         "austen@mail.com",      "British"));
                Author a3  = authorRepo.save(new Author("Mark Twain",          "twain@mail.com",       "American"));
                Author a4  = authorRepo.save(new Author("Leo Tolstoy",         "tolstoy@mail.com",     "Russian"));
                Author a5  = authorRepo.save(new Author("Gabriel García Márquez","garcia@mail.com",    "Colombian"));
                Author a6  = authorRepo.save(new Author("Fyodor Dostoevsky",   "dostoevsky@mail.com",  "Russian"));
                Author a7  = authorRepo.save(new Author("Virginia Woolf",      "woolf@mail.com",       "British"));
                Author a8  = authorRepo.save(new Author("Ernest Hemingway",    "hemingway@mail.com",   "American"));
                Author a9  = authorRepo.save(new Author("Franz Kafka",         "kafka@mail.com",       "Czech"));
                Author a10 = authorRepo.save(new Author("Toni Morrison",       "morrison@mail.com",    "American"));

                bookRepo.saveAll(List.of(
                    new Book("1984",                        "Dystopian Fiction",  1949, a1),
                    new Book("Pride and Prejudice",         "Romance",            1813, a2),
                    new Book("Adventures of Huckleberry Finn","Adventure",        1884, a3),
                    new Book("War and Peace",               "Historical Fiction", 1869, a4),
                    new Book("One Hundred Years of Solitude","Magical Realism",   1967, a5),
                    new Book("Crime and Punishment",        "Psychological",      1866, a6),
                    new Book("Mrs Dalloway",                "Modernist Fiction",  1925, a7),
                    new Book("The Old Man and the Sea",     "Literary Fiction",   1952, a8),
                    new Book("The Metamorphosis",           "Absurdist Fiction",  1915, a9),
                    new Book("Beloved",                     "Historical Fiction", 1987, a10)
                ));

                System.out.println("✅  Database seeded: 10 Authors and 10 Books inserted.");
            }
        };
    }
}
