package org.library.app.repository;

import org.library.app.modelo.User;

import java.util.List;

public interface UserRepository {

    void save(User user);
    User findById(Long id);
    User findByEmail(String email);
    List<User> findAll();
    void update(User user);
    void delete(Long id);
}
