package org.library.app.servicio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.library.app.exepciones.DuplicateEntity;
import org.library.app.exepciones.BookNotAble;
import org.library.app.exepciones.UserNotFound;
import org.library.app.modelo.Author;
import org.library.app.modelo.Book;
import org.library.app.modelo.Library;
import org.library.app.modelo.User;
import org.library.app.repository.AuthorRepository;
import org.library.app.repository.BookRepository;
import org.library.app.repository.LibraryRepository;
import org.library.app.repository.UserRepository;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LibraryServiceTest {

    private BookRepository bookRepository;
    private UserRepository userRepository;
    private AuthorRepository authorRepository;
    private LibraryRepository libraryRepository;

    private LibraryService service;

    @BeforeEach
    void setUp() {

        // Crear mocks
        bookRepository = mock(BookRepository.class);
        userRepository = mock(UserRepository.class);
        authorRepository = mock(AuthorRepository.class);
        libraryRepository = mock(LibraryRepository.class);

        service = new LibraryService(
                bookRepository,
                userRepository,
                authorRepository,
                libraryRepository
        );
    }

    @Test
    void addBook() {
        Author author = crearAuthor(1).get(0);
        Book book = crearBook(author, 1).get(0);

        // Simulacion
        when(bookRepository.findByIsbn("ISBN1")).thenReturn(null);

        // Ejecutamos el metodo
        service.addBook(book);

        // Validamos
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    void addExistingBook() {
        Author author = crearAuthor(1).get(0);
        Book book = crearBook(author, 1).get(0);

        // Simulacion
        when(bookRepository.findByIsbn("ISBN1")).thenReturn(book);

        // Ejecutamos el metodo
        assertThrows(DuplicateEntity.class, () -> service.addBook(book));

        // Validamos
        verify(bookRepository, never()).save(any());
    }

    @Test
    void getAllBooks() {
        int books = 3;
        Author author = crearAuthor(1).get(0);
        List<Book> booksListExpected = crearBook(author, books);

        // Simulacion
        when(bookRepository.findAll()).thenReturn(booksListExpected);

        // Ejecucion
        List<Book> booksListActual = service.getAllBooks();

        // Validamos
        assertNotNull(booksListActual);
        assertEquals(books, booksListActual.size());
        assertEquals(booksListExpected, booksListActual);
    }

    @Test
    void getAllBooksNoExistent() {

        // Simulacion
        when(bookRepository.findAll()).thenReturn(List.of());

        // Ejecucion
        List<Book> booksListActual = service.getAllBooks();

        // Validamos
        assertTrue(booksListActual.isEmpty());
    }

    @Test
    void getBook() {
        long idBook = 1;
        Author author = crearAuthor(1).get(0);
        Book bookExpected = crearBook(author, 1).get(0);

        // Simulacion
        when(bookRepository.findById(idBook)).thenReturn(bookExpected);

        // Ejecucion
        Book bookActual = service.getBook(idBook);

        // Validamos
        assertEquals(bookExpected.getTitle(), bookActual.getTitle());
        assertEquals(bookExpected.getIsbn(), bookActual.getIsbn());
        assertEquals(bookExpected.getAuthor(), bookActual.getAuthor());
        assertEquals(bookExpected.getYear(), bookActual.getYear());
    }

    @Test
    void getBookNoExistent() {
        long idBook = 1;
        Author author = crearAuthor(1).get(0);
        Book bookExpected = crearBook(author, 1).get(0);

        // Simulacion
        when(bookRepository.findById(idBook)).thenReturn(null);

        // Ejecucion
        assertThrows( BookNotAble.class, () -> service.getBook(idBook));

        // Validamos
        verify(bookRepository).findById(idBook);
    }

    @Test
    void updateBook() {
        Author author = crearAuthor(1).get(0);
        Book book = crearBook(author, 1).get(0);

        // Simulacion
        when(bookRepository.findById(book.getId())).thenReturn(book);

        //Ejecucion
        service.updateBook(book);

        // Validamos
        verify(bookRepository).update(book);
    }

    @Test
    void updateBookNotFound(){
        Author author = crearAuthor(1).get(0);
        Book book = crearBook(author, 1).get(0);

        // Simulacion
        when(bookRepository.findById(book.getId())).thenReturn(null);

        // Ejecucion
        BookNotAble exception = assertThrows(BookNotAble.class, () -> service.updateBook(book));

        // Validacion
        assertEquals("Libro no encontrado", exception.getMessage());
        verify(bookRepository, never()).update(any());
    }

    @Test
    void deleteBook() {
        Author author = crearAuthor(1).get(0);
        Book book = crearBook(author, 1).get(0);
        book.setId(1L);

        // Simulacion
        when(bookRepository.findById(1L)).thenReturn(book);

        // Ejecucion
        service.deleteBook(1L);

        // Verificamos
        verify(bookRepository).delete(1L);
    }

    @Test
    void deleteBookNotFound(){

        // Simulacion
        when(bookRepository.findById(1L)).thenReturn(null);

        // Ejecucion
        BookNotAble exception =
                assertThrows(
                        BookNotAble.class,
                        () -> service.deleteBook(1L)
                );

        // Verificamos
        assertEquals("Libro no encontrado", exception.getMessage());
        verify(bookRepository, never()).delete(anyLong());

    }

    @Test
    void addUser() {
        User user = crearUsuario(1).get(0);

        // Simulacion
        when(userRepository.findByEmail(user.getEmail())).thenReturn(null);

        // Ejecucion
        service.addUser(user);

        // Verificamos
        verify(userRepository).save(user);
    }

    @Test
    void addUserDuplicate() {
        User user = crearUsuario(1).get(0);

        // Simulacion
        when(userRepository.findByEmail(user.getEmail())).thenReturn(user);

        // Ejecucion
        DuplicateEntity exception = assertThrows(
                DuplicateEntity.class,
                () -> service.addUser(user));

        // Verificamos
        assertEquals("Usuario ya registrado", exception.getMessage());
        verify(userRepository, never()).save(user);
    }


    @Test
    void getAllUsers() {
        int users = 3;
        List<User> usersListExpected = crearUsuario(users);

        // Simulacion
        when(userRepository.findAll()).thenReturn(usersListExpected);

        // Ejecucion
        List<User> usersListActual = service.getAllUsers();

        // Validamos
        assertNotNull(usersListActual);
        assertEquals(users, usersListActual.size());
        assertEquals(usersListExpected, usersListActual);
    }

    @Test
    void getAllUsersNoExistent() {

        // Simulacion
        when(userRepository.findAll()).thenReturn(List.of());

        // Ejecucion
        List<User> usersListActual = service.getAllUsers();

        // Validamos
        assertTrue(usersListActual.isEmpty());
    }

    @Test
    void deleteUser() {
        User user = crearUsuario(1).get(0);

        // Simulacion
        when(userRepository.findById(1L)).thenReturn(user);

        service.deleteUser(1L);

        verify(userRepository).delete(1L);
    }

    @Test
    void deleteUserNotFound(){

        // Simulacion
        when(userRepository.findById(1L)).thenReturn(null);

        // Ejecucion
        UserNotFound exception = assertThrows(
                        UserNotFound.class,
                        () -> service.deleteUser(1L)
                );

        // Validamos
        assertEquals("Usuario no encontrado", exception.getMessage());
        verify(userRepository, never()).delete(anyLong());
    }

    @Test
    void addAuthor() {
        Author author = crearAuthor(1).get(0);

        // Ejecucion
        service.addAuthor(author);

        // Verificamos
        verify(authorRepository).save(author);
    }

    @Test
    void getAuthors() {
        List<Author> authorsListExpected = crearAuthor(3);

        // Simulacion
        when(authorRepository.findAll()).thenReturn(authorsListExpected);

        // Ejecucion
        List<Author> authorListActual = service.getAuthors();

        // Validamos
        assertNotNull(authorListActual);
        assertEquals(3, authorListActual.size());
        assertEquals(authorsListExpected, authorListActual);
    }

    @Test
    void getAuthorsEmpty() {

        // Simulacion
        when(authorRepository.findAll()).thenReturn(Collections.emptyList());

        // Ejecucion
        List<Author> authorList = service.getAuthors();

        // Validamos
        verify(authorRepository).findAll();
    }

    @Test
    void addLibrary() {
        Library library = new Library("Biblioteca Central");

        // Ejecucion
        service.addLibrary(library);

        // Validamos
        verify(libraryRepository).save(library);
    }

    @Test
    void lendBook() {
        Author author = crearAuthor(1).get(0);
        Book book = crearBook(author, 1).get(0);
        User user = crearUsuario(1).get(0);

        // Simulacion
        when(bookRepository.findByIsbn("ISBN1")).thenReturn(book);
        when(userRepository.findByEmail("marco@gmail.com")).thenReturn(user);

        // Ejecucion
        service.lendBook(
                "ISBN1",
                "marco@gmail.com"
        );

        // Validamos
        assertFalse(book.isAvailable());
        assertEquals(1, user.getBorrowedBooks().size());
        verify(bookRepository).update(book);
        verify(userRepository).update(user);
    }

    @Test
    void lendBookNotAvailable() {

        Author author = crearAuthor(1).get(0);
        Book book = crearBook(author, 1).get(0);
        book.setAvailable(false);

        // Simulacion
        when(bookRepository.findByIsbn("ISBN1")).thenReturn(book);

        // Ejecucion
        assertThrows(
                BookNotAble.class,
                () -> service.lendBook(
                        "ISBN1",
                        "marco@gmail.com"
                )
        );
    }

    @Test
    void lendBookUserNotFound() {

        Author author = crearAuthor(1).get(0);

        Book book = crearBook(author, 1).get(0);

        // Simulacion
        when(bookRepository.findByIsbn("ISBN1")).thenReturn(book);
        when(userRepository.findByEmail("marco@gmail.com")).thenReturn(null);

        // Ejecucion
        assertThrows(
                UserNotFound.class,
                () -> service.lendBook(
                        "ISBN1",
                        "marco@gmail.com"
                )
        );
    }

    @Test
    void returnBook() {
        Author author = crearAuthor(1).get(0);
        Book book = crearBook(author, 1).get(0);
        book.setAvailable(false);
        User user = crearUsuario(1).get(0);

        user.getBorrowedBooks().add(book);

        // Simulacion
        when(userRepository.findByEmail("marco@gmail.com")).thenReturn(user);

        // Ejecucion
        service.returnBook("ISBN1", "marco@gmail.com");

        // Validamos
        assertTrue(book.isAvailable());
        assertEquals(0, user.getBorrowedBooks().size());
        verify(bookRepository).update(book);
        verify(userRepository).update(user);
    }

    @Test
    void returnBookUserNotFound(){

        // Simulacion
        when(userRepository.findByEmail("marco@gmail.com")).thenReturn(null);

        // Ejecucion
        UserNotFound exception = assertThrows(
                        UserNotFound.class,
                        () -> service.returnBook(
                                "ISBN111",
                                "marco@gmail.com"
                        )
                );

        // Validamos
        assertEquals("Usuario no encontrado", exception.getMessage());
    }

    @Test
    void returnBookNotFound(){
        User user = crearUsuario(1).get(0);

        // Simulacion
        when(userRepository.findByEmail("marco@gmail.com")).thenReturn(user);

        // Ejecucion
        BookNotAble exception = assertThrows(
                        BookNotAble.class,
                        () -> service.returnBook(
                                "ISBN999",
                                "marco@gmail.com"
                        )
                );

        // Validamos
        assertEquals("Libro no encontrado", exception.getMessage());
        verify(bookRepository, never()).update(any());
    }

    private List<Author> crearAuthor(int elementos) {
        return IntStream.range(1, elementos+1).mapToObj(i -> {
            Author author = new Author();
            author.setName("Gabriel");
            author.setLastName("García Márquez");
            author.setBiography("Escritor");
            return author;
        }).collect(Collectors.toList());
    }

    private List<User> crearUsuario(int elementos) {
        return IntStream.range(1, elementos+1).mapToObj(i -> {
            User user = new User();
            user.setName("Marco" + i);
            user.setEmail("marco@gmail.com");
            user.setPassword("12345" + i);
            return user;
        }).collect(Collectors.toList());

    }

    private List<Book> crearBook(Author author, int elementos) {
        return IntStream.range(1, elementos+1).mapToObj(i -> {
            Book book = new Book();
            book.setTitle("Libro" + i);
            book.setAuthor(author);
            book.setYear(i);
            book.setIsbn("ISBN" + i);
            return book;
        }).collect(Collectors.toList());

    }
}