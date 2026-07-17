package com.inforcol.seguros.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inforcol.seguros.model.BookModel;
import com.inforcol.seguros.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<BookModel> getBooks() {
        return bookRepository.findAll();
    }

    public Optional<BookModel> getBook(Long id) {
        return bookRepository.findById(id);
    }

    public Optional<BookModel> getBookByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    public BookModel createBook(BookModel book) {
        return bookRepository.save(book);
    }

    public BookModel updateBook(Long id, BookModel updateBook) {
        BookModel book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        book.setTitle(updateBook.getTitle());
        book.setCode(updateBook.getCode());

        return bookRepository.save(book);
    }

    public Optional<BookModel> deleteBook(Long id) {
        Optional<BookModel> book = bookRepository.findById(id);

        if (book.isPresent()) {
            bookRepository.deleteById(id);
        }

        return book;
    }

}
