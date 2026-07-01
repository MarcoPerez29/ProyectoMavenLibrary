package org.library.app.servicio;

import org.library.app.modelo.*;
import org.library.app.exepciones.*;
import org.library.app.repository.AuthorRepository;
import org.library.app.repository.BookRepository;
import org.library.app.repository.LibraryRepository;
import org.library.app.repository.UserRepository;

import java.util.List;


public class LibraryService {
    private BookRepository bookRepository;
    private UserRepository userRepository;
    private AuthorRepository authorRepository;
    private LibraryRepository libraryRepository;

    public LibraryService(
            BookRepository bookRepository,
            UserRepository userRepository,
            AuthorRepository authorRepository,
            LibraryRepository libraryRepository){

        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.authorRepository = authorRepository;
        this.libraryRepository = libraryRepository;
    }

    // --- BOOK ---

    public void addBook(Book book){

        Book existing =
                bookRepository.findByIsbn(
                        book.getIsbn()
                );

        if(existing != null){
            throw new DuplicateEntity(
                    "El libro ya existe"
            );
        }
        bookRepository.save(book);
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book getBook(Long id){
        Book book = bookRepository.findById(id);

        if (book == null) {
            throw new BookNotAble("Libro no encontrado");
        }

        return book;
    }

    public void updateBook(Book book){
        Book existingBook = bookRepository.findById(book.getId());

        if (existingBook == null) {
            throw new BookNotAble("Libro no encontrado");
        }
        bookRepository.update(book);
    }

    public void deleteBook(Long id){
        Book book = bookRepository.findById(id);

        if (book == null) {
            throw new BookNotAble("Libro no encontrado");
        }
        bookRepository.delete(id);
    }

    // --- User ---

    public void addUser(User user){

        User existingUser = userRepository.findByEmail(user.getEmail());

        if(existingUser != null){
            throw new DuplicateEntity(
                    "Usuario ya registrado"
            );
        }

        userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public void deleteUser(Long id){
        User user = userRepository.findById(id);

        if(user == null) {
            throw new UserNotFound("Usuario no encontrado");
        }

        userRepository.delete(id);
    }

    // --- Author ----

    public void addAuthor(Author author) {
        authorRepository.save(author);
    }

    public List<Author> getAuthors() {
        return authorRepository.findAll();
    }

    // --- Libreria ---

    public void addLibrary(Library library){
        libraryRepository.save(library);
    }

// --- Lógica de prestamos ---

    public void lendBook(
            String isbn,
            String email){

        Book book = bookRepository.findByIsbn(isbn);

        if(book == null){
            throw new BookNotAble("Libro no encontrado");
        }

        if(!book.isAvailable()){
            throw new BookNotAble("Libro no disponible");
        }

        User user =
                userRepository.findByEmail(email);
        if(user == null){
            throw new UserNotFound("Usuario no encontrado");
        }

        book.setAvailable(false);
        user.getBorrowedBooks()
                .add(book);

        bookRepository.update(book);
        userRepository.update(user);
    }

    public void returnBook(String isbn, String email){

        User user = userRepository.findByEmail(email);

        if(user==null){
            throw new UserNotFound("Usuario no encontrado");
        }

        Book book=
                user.getBorrowedBooks()
                        .stream()
                        .filter(
                                b->b.getIsbn().equals(isbn)
                        )
                        .findFirst()
                        .orElseThrow(
                                ()->new BookNotAble(
                                        "Libro no encontrado"
                                )
                        );

        user.getBorrowedBooks().remove(book);
        book.setAvailable(true);
        bookRepository.update(book);
        userRepository.update(user);
    }
}