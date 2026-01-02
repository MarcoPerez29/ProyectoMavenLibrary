package org.library.app.modelo;

import java.util.ArrayList;
import java.util.List;

public class Autor {

    private String name;
    private String lastName;
    private String biography;
    private List<Book> books = new ArrayList<>();

    public Autor(String name, String lastName, String biography) {
        this.name = name;
        this.lastName = lastName;
        this.biography = biography;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    public String getFullName() {
        return name + " " + lastName;
    }
}
