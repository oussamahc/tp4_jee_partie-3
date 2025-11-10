package com.demo;

import jakarta.persistence.*;
import java.util.List;


@Entity
@DiscriminatorValue("PUBLISHER")
public class Publisher extends Person {
    @OneToMany(mappedBy = "publisher", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Book> books;

    private String location;

    public Publisher() {}
    public Publisher(String name) { super.setName(name); }

    // Getters & Setters
    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
