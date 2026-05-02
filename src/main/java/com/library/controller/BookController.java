package com.library.controller;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.service.AuthorService;
import com.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.NoSuchElementException;

/**
 * Handles all HTTP requests for Book CRUD operations.
 */
@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService   bookService;
    private final AuthorService authorService;

    @Autowired
    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService   = bookService;
        this.authorService = authorService;
    }

    // ----------------------------------------------------------------
    // READ – list all books (uses INNER JOIN query)
    // ----------------------------------------------------------------
    @GetMapping
    public String listBooks(@RequestParam(required = false) String keyword, Model model) {
        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("books",   bookService.search(keyword));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("books", bookService.findAllWithAuthorDetails());
        }
        return "books/list";
    }

    // ----------------------------------------------------------------
    // CREATE – show form
    // ----------------------------------------------------------------
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book",    new Book());
        model.addAttribute("authors", authorService.findAll());
        return "books/add";
    }

    // ----------------------------------------------------------------
    // CREATE – process form
    // ----------------------------------------------------------------
    @PostMapping("/add")
    public String saveBook(@Valid @ModelAttribute("book") Book book,
                           BindingResult result,
                           @RequestParam("authorId") Long authorId,
                           RedirectAttributes redirectAttrs,
                           Model model) {

        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            return "books/add";
        }

        try {
            Author author = new Author();
            author.setId(authorId);
            book.setAuthor(author);

            bookService.save(book);
            redirectAttrs.addFlashAttribute("successMsg",
                    "Book '" + book.getTitle() + "' added successfully!");
            return "redirect:/books";

        } catch (IllegalArgumentException | NoSuchElementException e) {
            model.addAttribute("errorMsg", e.getMessage());
            model.addAttribute("authors", authorService.findAll());
            return "books/add";

        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMsg", "Database integrity violation occurred.");
            model.addAttribute("authors", authorService.findAll());
            return "books/add";
        }
    }

    // ----------------------------------------------------------------
    // UPDATE – show edit form
    // ----------------------------------------------------------------
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttrs) {
        return bookService.findById(id)
                .map(book -> {
                    model.addAttribute("book",    book);
                    model.addAttribute("authors", authorService.findAll());
                    return "books/edit";
                })
                .orElseGet(() -> {
                    redirectAttrs.addFlashAttribute("errorMsg",
                            "Book with id " + id + " not found.");
                    return "redirect:/books";
                });
    }

    // ----------------------------------------------------------------
    // UPDATE – process edit form
    // ----------------------------------------------------------------
    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             @RequestParam("authorId") Long authorId,
                             RedirectAttributes redirectAttrs,
                             Model model) {

        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            return "books/edit";
        }

        try {
            Author author = new Author();
            author.setId(authorId);
            book.setAuthor(author);

            bookService.update(id, book);
            redirectAttrs.addFlashAttribute("successMsg", "Book updated successfully!");
            return "redirect:/books";

        } catch (IllegalArgumentException | NoSuchElementException e) {
            model.addAttribute("errorMsg", e.getMessage());
            model.addAttribute("authors", authorService.findAll());
            return "books/edit";
        }
    }

    // ----------------------------------------------------------------
    // DELETE
    // ----------------------------------------------------------------
    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id,
                             RedirectAttributes redirectAttrs) {
        try {
            bookService.deleteById(id);
            redirectAttrs.addFlashAttribute("successMsg", "Book deleted.");
        } catch (NoSuchElementException e) {
            redirectAttrs.addFlashAttribute("errorMsg", e.getMessage());
        }
        return "redirect:/books";
    }
}
