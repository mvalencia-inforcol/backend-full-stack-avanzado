package com.inforcol.seguros.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inforcol.seguros.model.BookModel;
import com.inforcol.seguros.service.BookService;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/books")
@Slf4j
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookModel>> getBooks() {
        log.info("BookController -> getBooks()");
        return ResponseEntity.ok(bookService.getBooks());
    }

    @GetMapping("/{id}")
    public Optional<BookModel> getBookById(@PathVariable Long id) {
        return bookService.getBook(id) ;
    }

    @PostMapping
    public ResponseEntity<BookModel> createBook(
        @RequestBody BookModel book
    ) {
        return ResponseEntity.ok(bookService.createBook(book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookModel> putBook(
        @PathVariable Long id, 
        @RequestBody BookModel book
    ) {
        return ResponseEntity.ok(bookService.updateBook(id, book));
    }

    @DeleteMapping("/{id}")
    public Optional<BookModel> deleteBook(@PathVariable Long id) {
        return bookService.deleteBook(id);
    }

}
