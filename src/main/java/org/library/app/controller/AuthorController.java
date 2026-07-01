package org.library.app.controller;

import jakarta.persistence.EntityManager;
import org.library.app.factory.ConnectionFactory;
import org.library.app.modelo.Author;
import org.library.app.repository.AuthorRepository;

import java.util.List;

public class AuthorController implements AuthorRepository {

    private EntityManager entityManager = ConnectionFactory.getEntityManager();

    @Override
    public void save(Author author){
        entityManager.getTransaction().begin();
        entityManager.persist(author);
        entityManager.getTransaction().commit();
    }

    @Override
    public Author findById(Long id){
        return entityManager.find(
                Author.class,
                id
        );

    }

    @Override
    public List<Author> findAll(){

        return entityManager.createQuery(
                "FROM Author",
                Author.class
        ).getResultList();

    }

    @Override
    public void update(Author author){
        entityManager.getTransaction().begin();
        entityManager.merge(author);
        entityManager.getTransaction().commit();
    }

    @Override
    public void delete(Long id){
        Author author =
                findById(id);
        entityManager.getTransaction().begin();
        entityManager.remove(author);
        entityManager.getTransaction().commit();
    }
}
