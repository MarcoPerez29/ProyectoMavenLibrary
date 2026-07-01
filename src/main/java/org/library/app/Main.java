package org.library.app;
import org.library.app.controller.AuthorController;
import org.library.app.controller.BookController;
import org.library.app.controller.LibraryController;
import org.library.app.controller.UserController;
import org.library.app.modelo.*;
import org.library.app.repository.AuthorRepository;
import org.library.app.repository.BookRepository;
import org.library.app.repository.LibraryRepository;
import org.library.app.repository.UserRepository;
import org.library.app.servicio.LibraryService;

public class Main {
    public static void main(String[] args) {
        BookRepository bookRepository = new BookController();
        UserRepository userRepository = new UserController();
        AuthorRepository authorRepository = new AuthorController();
        LibraryRepository libraryRepository = new LibraryController();


        LibraryService service = new LibraryService(bookRepository, userRepository, authorRepository, libraryRepository);

        Author author =
                new Author("Gabriel", "Garcia", "Escritor");

        Book book =
                new Book("Cien años de soledad", author, 1967, "ISBN111");

        User user =
                new User("Marco", "marco@gmail.com", "12345");

        service.addBook(book);
        service.addUser(user);
        service.lendBook("ISBN111", "marco@gmail.com");

        System.out.println(
                service.getAllBooks()
        );

    }

}

