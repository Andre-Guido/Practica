package com.biblioteca.servicio;

import com.biblioteca.modelo.Libro;

public class LibroService {
    private Libro[] libros;
    private int pos = 0;

    public LibroService() {
        this.libros = new Libro[10];
    }

    public Libro[] getLibros(){
        return this.libros;
    }

    public void setLibros(Libro [] libros){
        this.libros = libros;
    }

    public void agregarLibros(String id_book, String book_title, String book_author, Boolean availability){
        Libro libro = new Libro(id_book, book_title, book_author, availability);
        libros [pos] = libro;
        pos++;
    }
}
