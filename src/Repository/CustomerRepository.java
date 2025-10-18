package com.Bookstore2.Repository;

import com.Bookstore2.Domain1.Customer;
import java.util.List;
import java.util.Optional;

//Repository for customer information
public interface CustomerRepository {
    Customer save(Customer c);
    Optional<Customer> findById(String id);
    List<Customer> findAll();
}
