package org.library.app.repository;

import org.library.app.modelo.Library;

import java.util.List;

public interface LibraryRepository {
    void save(Library library);
    Library findById(Long id);
    List<Library> findAll();
    void update(Library library);
    void delete(Long id);
}
