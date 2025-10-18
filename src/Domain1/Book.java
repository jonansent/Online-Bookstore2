
package com.Bookstore2.Domain1;

import com.Bookstore2.Domain1.notifications.PriceObserver;
import com.Bookstore2.Domain1.notifications.PriceSubject;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

//Adding a book using distinct features
public class Book implements PriceSubject {
     private final String id;
    private String title;
    private String author;
    private BigDecimal price;
    private int stock;

// observing price changes for books
    private final Set<PriceObserver> observers = new HashSet<>();

    public Book(String id, String title, String author, BigDecimal price, int stock) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }
// acquiring the book using get methods and the unique book features
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public BigDecimal getPrice() { return price; }
    public int getStock() { return stock; }

// updating the observers in case of price changes
    public void setPrice(BigDecimal newPrice) {
        BigDecimal old = this.price;
        this.price = newPrice;
        if (old != null && newPrice.compareTo(old) < 0) {
            notifyPriceDrop(old, newPrice);
        }
    }

//updating the stock
    public void setStock(int stock) { this.stock = stock; }


    @Override public void addObserver(PriceObserver o) { observers.add(o); }
    @Override public void removeObserver(PriceObserver o) { observers.remove(o); }

    private void notifyPriceDrop(BigDecimal oldPrice, BigDecimal newPrice) {
        for (PriceObserver o : observers) {
            o.onPriceDropped(this, oldPrice, newPrice);
        }
    }

    @Override public boolean equals(Object o) { return o instanceof Book b && Objects.equals(id, b.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
