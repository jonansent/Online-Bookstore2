package com.Bookstore2.Services;

import com.Bookstore2.Domain1.Book;
import com.Bookstore2.Domain1.Order;
import com.Bookstore2.Repository.OrderRepository;

//Managing orders made by customers
public class OrderService {
    private final OrderRepository orders;

    public OrderService(OrderRepository orders) {
        this.orders = orders;
    }

    // Create a new order for a given customer
    public Order createOrder(String customerId) {
        Order o = new Order(customerId);
        return orders.save(o);
    }

    // Add a book to an order with a quantity (merge with existing)
    public void addItem(Order order, Book book, int quantity) {
        order.addItem(book, quantity);
        orders.save(order);
    }

    // Set an exact quantity for a given book in the order (0 removes it)
    public void setQuantity(Order order, Book book, int quantity) {
        order.setQuantity(book, quantity);
        orders.save(order);
    }
}

