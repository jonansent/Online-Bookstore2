package com.Bookstore2.Repository.Memory;

import com. Bookstore2.Domain1.Order;
import com.Bookstore2.Repository.OrderRepository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

//In memory storage of customer orders
public class InMemoryOrderRepository implements OrderRepository {
    private final Map<String, Order> data = new ConcurrentHashMap<>();

    @Override public Order save(Order o) {
        data.put(o.getId(), o);
        return o;
    }

    @Override public Optional<Order> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override public List<Order> findAll() {
        return new ArrayList<>(data.values());
    }
}

