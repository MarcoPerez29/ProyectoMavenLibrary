package org.library.app.repository;

import org.library.app.modelo.Book;

import java.util.List;

public interface BookRepository {

    void save(Book book);
    Book findById(Long id);
    Book findByIsbn(String isbn);
    List<Book> findAll();
    void update(Book book);
    void delete(Long id);

}
