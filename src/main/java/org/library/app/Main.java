package org.library.app;
import org.library.app.modelo.*;
import org.library.app.servicio.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Autor autor = new Autor("Gabriel", "García", "Escritor");
        Book book = new Book("Cien años de soledad", autor, 1967, "ISBN111");

        library.addBook(book);

        Usuario usuario = new Usuario("Marco", "marco@gmail.com", "12345");
        library.addUser(usuario);

        library.lendBook("ISBN111", "marco@gmail.com");
    }
}
