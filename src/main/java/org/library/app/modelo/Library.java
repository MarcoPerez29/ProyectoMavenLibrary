package org.library.app.modelo;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
public class Library {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany
    private List<Book> books = new ArrayList<>();

    public Library(){}

    public Library(String name){
        this.name=name;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public List<Book> getBooks(){
        return books;
    }

    public void setName(String name){
        this.name=name;
    }

    public void addBook(Book book){
        books.add(book);
    }

}
