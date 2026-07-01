package org.library.app.controller;

import jakarta.persistence.EntityManager;
import org.library.app.factory.ConnectionFactory;
import org.library.app.modelo.Library;
import org.library.app.repository.LibraryRepository;

import java.util.List;

public class LibraryController implements LibraryRepository {

    private EntityManager entityManager =
            ConnectionFactory.getEntityManager();

    @Override
    public void save(Library library){
        entityManager.getTransaction().begin();
        entityManager.persist(library);
        entityManager.getTransaction().commit();
    }

    @Override
    public Library findById(Long id){

        return entityManager.find(
                Library.class,
                id
        );

    }

    @Override
    public List<Library> findAll(){

        return entityManager.createQuery(
                "FROM Library",
                Library.class
        ).getResultList();

    }

    @Override
    public void update(Library library){
        entityManager.getTransaction().begin();
        entityManager.merge(library);
        entityManager.getTransaction().commit();
    }

    @Override
    public void delete(Long id){

        Library library =
                findById(id);

        entityManager.getTransaction().begin();
        entityManager.remove(library);
        entityManager.getTransaction().commit();
    }
}
