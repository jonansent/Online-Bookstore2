
package com.Bookstore2.Domain1;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

//manages book orders
public class Order {
    private final String id = UUID.randomUUID().toString();
    private final String customerId;
    private final Instant createdAt = Instant.now();


    private final Map<Book, Integer> items = new LinkedHashMap<>();

    public Order(String customerId) {
        this.customerId = customerId;
    }

    // getters
    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public Instant getCreatedAt() { return createdAt; }
    public Map<Book, Integer> getItems() { return items; } // exposing for read/printing

    // domain behavior: add or increase quantity for a book
    public void addItem(Book book, int quantity) {
        if (book == null) return;
        if (quantity <= 0) return;
        items.merge(book, quantity, Integer::sum); // if present, add; else set
    }

    // domain behavior: set a specific quantity (overwrites existing) ----
    public void setQuantity(Book book, int quantity) {
        if (book == null) return;
        if (quantity <= 0) {
            items.remove(book);
        } else {
            items.put(book, quantity);
        }
    }

    // derived value: total price = sum(price * qty)
    public BigDecimal total() {
        BigDecimal sum = BigDecimal.ZERO;
        for (Map.Entry<Book, Integer> e : items.entrySet()) {
            BigDecimal line = e.getKey().getPrice().multiply(BigDecimal.valueOf(e.getValue()));
            sum = sum.add(line);
        }
        return sum;
    }
}
