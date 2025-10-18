package com.Bookstore2.Repository;

import com.Bookstore2.Domain1.Book;
import java.util.List;
import java.util.Optional;

//Repository for books
public interface BookRepository {
    Book save(Book b);
    Optional<Book> findById(String id);
    List<Book> findAll();
    List<Book> searchByTitle(String q);
}
