package com.Bookstore2.Services;

import com.Bookstore2.Domain1.Book;
import com.Bookstore2.Domain1.Customer;
import com.Bookstore2.Domain1.notifications.PriceObserver;

import java.math.BigDecimal;
import java.util.*;

//notification services to customers in case of any changes
public class notificationService implements PriceObserver {
    // Map of bookId -> subscribers
    private final Map<String, Set<Customer>> subscriptions = new HashMap<>();

    // Allow a customer to subscribe to price changes of a specific book
    public void subscribe(Customer c, Book b) {
        subscriptions.computeIfAbsent(b.getId(), k -> new HashSet<>()).add(c);
        b.addObserver(this);
    }

    // Callback from Book when price decreases
    @Override
    public void onPriceDropped(Book book, BigDecimal oldPrice, BigDecimal newPrice) {
        Set<Customer> subs = subscriptions.getOrDefault(book.getId(), Set.of());
        for (Customer c : subs) {
            // For demo: print to console (can be replaced by email/SMS logic)
            System.out.printf("Email to %s <%s>: '%s' price dropped from %s to %s%n",
                    c.getName(), c.getEmail(), book.getTitle(), oldPrice, newPrice);
        }
    }
}

