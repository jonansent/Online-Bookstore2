package com.Bookstore2.Repository.Memory;

import com.Bookstore2.Domain1.Book;
import com.Bookstore2.Repository.BookRepository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

//In memory storage for books
public class InMemoryBookRepository implements BookRepository {
    private final Map<String, Book> data = new ConcurrentHashMap<>();

    @Override public Book save(Book b) {
        data.put(b.getId(), b);
        return b;
    }

    @Override public Optional<Book> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override public List<Book> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override public List<Book> searchByTitle(String q) {
        String s = q.toLowerCase();
        return data.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(s))
                .collect(Collectors.toList());
    }
}

