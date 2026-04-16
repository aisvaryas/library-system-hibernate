package com.example;
import java.util.List;
public class Admin {
    List<Book> books;

    public Admin(List<Book> books) {
        this.books = books;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    
    
}
