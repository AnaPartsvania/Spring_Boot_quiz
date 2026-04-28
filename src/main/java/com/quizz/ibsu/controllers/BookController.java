package com.quizz.ibsu.controllers;

import com.quizz.ibsu.entities.Book;
import com.quizz.ibsu.repositories.BookRepository;
import com.quizz.ibsu.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping("/all")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PostMapping("/author/{authorId}")
    public Book addBook(@RequestBody Book book, @PathVariable Long authorId) {
        return bookService.saveBook(book, authorId);
    }

}
