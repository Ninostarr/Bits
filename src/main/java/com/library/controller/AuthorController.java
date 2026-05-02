package com.library.controller;

import com.library.entity.Author;
import com.library.service.AuthorService;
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
 * Handles all HTTP requests for Author CRUD operations.
 */
@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // ----------------------------------------------------------------
    // READ – list all authors
    // ----------------------------------------------------------------
    @GetMapping
    public String listAuthors(Model model) {
        model.addAttribute("authors",    authorService.findAll());
        model.addAttribute("joinResult", authorService.findAuthorsWithBooks());
        return "authors/list";   // → /WEB-INF/views/authors/list.jsp
    }

    // ----------------------------------------------------------------
    // CREATE – show add form
    // ----------------------------------------------------------------
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        return "authors/add";
    }

    // ----------------------------------------------------------------
    // CREATE – process form submission
    // ----------------------------------------------------------------
    @PostMapping("/add")
    public String saveAuthor(@Valid @ModelAttribute("author") Author author,
                             BindingResult result,
                             RedirectAttributes redirectAttrs,
                             Model model) {

        // Return to form if validation errors exist
        if (result.hasErrors()) {
            return "authors/add";
        }

        try {
            authorService.save(author);
            redirectAttrs.addFlashAttribute("successMsg",
                    "Author '" + author.getName() + "' added successfully!");
            return "redirect:/authors";

        } catch (IllegalArgumentException e) {
            // Duplicate email
            model.addAttribute("errorMsg", e.getMessage());
            return "authors/add";

        } catch (DataIntegrityViolationException e) {
            // DB-level constraint violation (fallback)
            model.addAttribute("errorMsg",
                    "Database constraint violation: email may already exist.");
            return "authors/add";
        }
    }

    // ----------------------------------------------------------------
    // UPDATE – show edit form
    // ----------------------------------------------------------------
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttrs) {
        return authorService.findById(id)
                .map(author -> {
                    model.addAttribute("author", author);
                    return "authors/edit";
                })
                .orElseGet(() -> {
                    redirectAttrs.addFlashAttribute("errorMsg",
                            "Author with id " + id + " not found.");
                    return "redirect:/authors";
                });
    }

    // ----------------------------------------------------------------
    // UPDATE – process edit form
    // ----------------------------------------------------------------
    @PostMapping("/edit/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult result,
                               RedirectAttributes redirectAttrs,
                               Model model) {

        if (result.hasErrors()) {
            return "authors/edit";
        }

        try {
            authorService.update(id, author);
            redirectAttrs.addFlashAttribute("successMsg",
                    "Author updated successfully!");
            return "redirect:/authors";

        } catch (IllegalArgumentException | NoSuchElementException e) {
            model.addAttribute("errorMsg", e.getMessage());
            return "authors/edit";
        }
    }

    // ----------------------------------------------------------------
    // DELETE
    // ----------------------------------------------------------------
    @PostMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id,
                               RedirectAttributes redirectAttrs) {
        try {
            authorService.deleteById(id);
            redirectAttrs.addFlashAttribute("successMsg", "Author deleted.");
        } catch (NoSuchElementException | DataIntegrityViolationException e) {
            redirectAttrs.addFlashAttribute("errorMsg",
                    "Cannot delete author: they may still have books assigned.");
        }
        return "redirect:/authors";
    }
}
