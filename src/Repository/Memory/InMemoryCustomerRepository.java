package com.Bookstore2.Repository.Memory;

import com.Bookstore2.Domain1.Customer;
import com.Bookstore2.Repository.CustomerRepository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

//In memory storage for customers
public class InMemoryCustomerRepository implements CustomerRepository {
    private final Map<String, Customer> data = new ConcurrentHashMap<>();

    @Override public Customer save(Customer c) {
        data.put(c.getId(), c);
        return c;
    }

    @Override public Optional<Customer> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override public List<Customer> findAll() {
        return new ArrayList<>(data.values());
    }
}

