package org.library.app.servicio;

import org.library.app.modelo.*;
import org.library.app.exepciones.*;

import java.util.*;
import java.util.stream.Collectors;

public class Library {

    private List<Book> books = new ArrayList<>();
    private Map<String, Usuario> usuarios = new HashMap<>();
    private List<Autor> autores = new ArrayList<>();

    public void addBook(Book book) {
        if (books.contains(book)) {
            throw new DuplicateEntity("Ya existe este libro");
        }
        books.add(book);
        book.getAutor().addBook(book);
    }

    public List<Book> findBooksByYear(int year) {
        return books.stream()
                .filter(b -> b.getYear() == year)
                .collect(Collectors.toList());
    }

    public List<Book> findAvailableBooks() {
        return books.stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    public void addUser(Usuario usuario) {
        if (usuarios.containsKey(usuario.getEmail())) {
            throw new DuplicateEntity("Usuario duplicado");
        }
        usuarios.put(usuario.getEmail(), usuario);
    }

    public void lendBook(String string, String userEmail) {
        Book book = books.stream()
                .filter(b -> b.getString().equals(string))
                .findFirst()
                .orElseThrow(() -> new BookNotAble("El libro no se ha encontrado"));

        if (!book.isAvailable()) {
            throw new BookNotAble("Libro no disponible");
        }

        Usuario usuario = Optional.ofNullable(usuarios.get(userEmail))
                .orElseThrow(() -> new UserNotFound("Usuario no encontrado"));

        book.setAvailable(false);
        usuario.getBorrowedBooks().add(book);
    }

}
