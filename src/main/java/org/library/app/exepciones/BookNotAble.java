package org.library.app.exepciones;

public class BookNotAble extends RuntimeException{
    public BookNotAble(String mensaje){
        super(mensaje);
    }
}
