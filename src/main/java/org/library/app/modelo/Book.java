package org.library.app.modelo;

import java.util.Objects;

public class Book {

    private String title;
    private Autor autor;
    private int year;
    private String string;
    private boolean available = true;

    public Book(String title, Autor autor, int year, String string) {
        this.title = title;
        this.autor = autor;
        this.year = year;
        this.string = string;
    }

    public String getTitle() {
        return title;
    }

    public Autor getAutor() {
        return autor;
    }

    public int getYear() {
        return year;
    }

    public String getString() {
        return string;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return Objects.equals(string, book.string);
    }
}
