package com.example.booklibrary.service;

import com.example.booklibrary.exception.BookNotFoundException;
import com.example.booklibrary.exception.DuplicateIsbnException;
import com.example.booklibrary.model.Book;
import com.example.booklibrary.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book createBook(Book book) {
        // Проверяем уникальность ISBN
        Book existingBook = bookRepository.findByIsbn(book.getIsbn());
        if (existingBook != null) {
            throw new DuplicateIsbnException("Book with ISBN " + book.getIsbn() + " already exists");
        }

        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book with id " + id + " not found"));

        // Проверяем, если ISBN изменяется, что он уникальный
        if (!book.getIsbn().equals(bookDetails.getIsbn())) {
            Book existingByIsbn = bookRepository.findByIsbn(bookDetails.getIsbn());
            if (existingByIsbn != null && !existingByIsbn.getId().equals(id)) {
                throw new DuplicateIsbnException("Book with ISBN " + bookDetails.getIsbn() + " already exists");
            }
        }

        // Обновляем поля
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setPublicationYear(bookDetails.getPublicationYear());
        book.setIsbn(bookDetails.getIsbn());
        book.setGenre(bookDetails.getGenre());

        return bookRepository.save(book);
    }

    public boolean deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return true;
        }
        throw new BookNotFoundException("Book with id " + id + " not found");
    }
}