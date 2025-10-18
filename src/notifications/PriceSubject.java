package com.Bookstore2.Domain1.notifications;

/**
 * SUBJECT:
 * Implemented by classes that broadcast price changes (Book).
 */
public interface PriceSubject {
    void addObserver(PriceObserver o);
    void removeObserver(PriceObserver o);
}
