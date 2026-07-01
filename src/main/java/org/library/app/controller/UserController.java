package org.library.app.controller;

import jakarta.persistence.EntityManager;
import org.library.app.factory.ConnectionFactory;
import org.library.app.modelo.User;
import org.library.app.repository.UserRepository;

import java.util.List;

public class UserController implements UserRepository {

    private EntityManager entityManager = ConnectionFactory.getEntityManager();

    @Override
    public void save(User user) {

    }

    @Override
    public User findById(Long id) {
        return null;
    }

    @Override
    public User findByEmail(String email) {
        List<User> users =
                entityManager.createQuery("SELECT u FROM User u WHERE u.email=:email", User.class)
                        .setParameter("email", email)
                        .getResultList();

        return users.isEmpty() ? null : users.get(0);
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public void update(User user) {

    }

    @Override
    public void delete(Long id) {

    }
}
