package com.Bookstore2.Services;

import com.Bookstore2.Domain1.Book;
import com.Bookstore2.Repository.BookRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

//managing book services
public class BookService {
    private final BookRepository books;

    public BookService(BookRepository books) {
        this.books = books;
    }

    // Create a new Book and persist it
    public Book addBook(String id, String title, String author, BigDecimal price, int stock) {
        Book b = new Book(id, title, author, price, stock);
        return books.save(b);
    }

    // Find a book by id
    public Optional<Book> find(String id) {
        return books.findById(id);
    }

    // List all books
    public List<Book> list() {
        return books.findAll();
    }

    // Update the price; Book will notify observers if price decreased
    public void changePrice(String id, BigDecimal newPrice) {
        books.findById(id).ifPresent(b -> {
            b.setPrice(newPrice);
            books.save(b);
        });
    }
}

