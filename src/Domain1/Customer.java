
package com.Bookstore2.Domain1;

import java.util.UUID;

//Storing information about the customer
public class Customer {
    private final String id;
    private final String name;
    private final String email;

    public Customer(String name, String email) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
    }

    // getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}