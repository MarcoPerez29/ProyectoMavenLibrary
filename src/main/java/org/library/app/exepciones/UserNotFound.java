package org.library.app.exepciones;

public class UserNotFound extends RuntimeException{
    public UserNotFound(String mensaje) {
        super(mensaje);
    }
}
