package com.Bookstore2.Domain1.notifications;

import com.Bookstore2.Domain1.Book;
import java.math.BigDecimal;

/**
 * OBSERVER:
 * Anyone who wants to be notified when a Book price drops implements this.
 */
public interface PriceObserver {
    void onPriceDropped(Book book, BigDecimal oldPrice, BigDecimal newPrice);
}

