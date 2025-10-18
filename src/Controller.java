package com.Bookstore2.Controller;

import com.Bookstore2.Domain1.*;
import com.Bookstore2.Repository.Memory.*;
import com.Bookstore2.Services.*;

import java.math.BigDecimal;


public class Controller {
    public static void main(String[] args) {
        // ---- Repositories (in-memory) ----
        var bookRepo = new InMemoryBookRepository();
        var orderRepo = new InMemoryOrderRepository();
        var customerRepo = new InMemoryCustomerRepository();

        // ---- Services ----
        var bookService = new BookService(bookRepo);
        var orderService = new OrderService(orderRepo);
        var notificationService = new notificationService();

        // 1) Seed books
        bookService.addBook("B-101", "Clean Code", "Robert C. Martin",
                new BigDecimal("120000"), 10);
        bookService.addBook("B-102", "Effective Java", "Joshua Bloch",
                new BigDecimal("150000"), 8);

        // 2) Create a customer
        var alice = new Customer("Alice", "alice@example.com");
        customerRepo.save(alice);

        // 3) Subscribe Alice to price alerts for "Clean Code"
        var cleanCode = bookService.find("B-101").orElseThrow();
        notificationService.subscribe(alice, cleanCode);

        // 4) Create an order and add items
        var order = orderService.createOrder(alice.getId());
        orderService.addItem(order, cleanCode, 1); // add 1 copy
        var effectiveJava = bookService.find("B-102").orElseThrow();
        orderService.addItem(order, effectiveJava, 2); // add 2 copies

        // 5) Trigger a price drop on "Clean Code"
        bookService.changePrice("B-101", new BigDecimal("99000")); // should print notification

        // 6) Print summary
        System.out.println("\n--- ORDER SUMMARY ---");
        System.out.println("Customer: " + alice.getName());
        System.out.println("Order ID: " + order.getId());
        System.out.println("Items count: " + order.getItems().size());
        System.out.println("Total: " + order.total());
    }
}

