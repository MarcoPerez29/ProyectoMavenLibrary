package org.library.app.repository;
import org.library.app.modelo.Author;
import java.util.List;

public interface AuthorRepository {
    void save(Author author);
    Author findById(Long id);
    List<Author> findAll();
    void update(Author author);
    void delete(Long id);
}
