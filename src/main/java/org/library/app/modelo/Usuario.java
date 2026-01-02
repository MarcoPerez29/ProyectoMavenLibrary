package org.library.app.modelo;

import java.util.LinkedList;
import java.util.Queue;

public class Usuario {

    private String name;
    private String email;
    private String password;
    private Queue<Book> borrowedBooks = new LinkedList<>();

    public Usuario(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public Queue<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public String getEmail() {
        return email;
    }
}
