package org.library.app.controller;

import jakarta.persistence.EntityManager;
import org.library.app.factory.ConnectionFactory;
import org.library.app.modelo.Book;
import org.library.app.repository.BookRepository;

import java.util.List;

public class BookController implements BookRepository {

    private EntityManager entityManager = ConnectionFactory.getEntityManager();


    @Override
    public void save(Book book) {
        entityManager.getTransaction().begin();
        entityManager.persist(book);
        entityManager.getTransaction().commit();
    }

    @Override
    public Book findById(Long id) {
        return entityManager.find(Book.class, id);
    }

    @Override
    public Book findByIsbn(String isbn){

        List<Book> books =
                entityManager.createQuery("SELECT b FROM Book b WHERE b.isbn=:isbn", Book.class)
                        .setParameter("isbn", isbn)
                        .getResultList();

        return books.isEmpty() ? null : books.get(0);
    }

    @Override
    public List<Book> findAll() {
        return entityManager.createQuery("FROM Book", Book.class).getResultList();
    }

    @Override
    public void update(Book book) {
        entityManager.getTransaction().begin();
        entityManager.merge(book);
        entityManager.getTransaction().commit();

    }

    @Override
    public void delete(Long id) {

        Book book = findById(id);
        entityManager.getTransaction().begin();
        entityManager.remove(book);
        entityManager.getTransaction().commit();

    }
}
