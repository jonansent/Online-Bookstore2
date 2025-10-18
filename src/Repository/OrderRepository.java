package com.Bookstore2.Repository;

import com.Bookstore2.Domain1.Order;
import java.util.List;
import java.util.Optional;

//Repository for Orders made by customers
public interface OrderRepository {
    Order save(Order o);
    Optional<Order> findById(String id);
    List<Order> findAll();
}

