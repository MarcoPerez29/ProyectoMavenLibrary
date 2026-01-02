package org.library.app.exepciones;

public class DuplicateEntity extends RuntimeException{
    public DuplicateEntity(String mensaje) {
        super(mensaje);
    }
}
