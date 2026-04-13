package com.biblioteca.modelo;

import java.util.Objects;

public class Libro {
    // Declaración de atributos de la clase Libro.
    private String id_book;
    private String book_title;
    private String book_author;
    private boolean book_availability;

    // Constructor vacío.
    public Libro() {
    }

    // Constructor con atributos de clase.
    public Libro(String id_book, String book_title, String book_author, boolean book_availability) {
        this.id_book = id_book;
        this.book_title = book_title;
        this.book_author = book_author;
        this.book_availability = book_availability;
    }

    // Métodos getter y setter.
    public String getId_book() {
        return id_book;
    }

    public void setId_book(String id_book) {
        this.id_book = id_book;
    }

    public String getBook_title() {
        return book_title;
    }

    public void setBook_title(String book_title) {
        this.book_title = book_title;
    }

    public String getBook_author() {
        return book_author;
    }

    public void setBook_author(String book_author) {
        this.book_author = book_author;
    }

    public boolean isBook_availability() {
        return book_availability;
    }

    public void setBook_availability(boolean book_availability) {
        this.book_availability = book_availability;
    }

    // Métodos equals() y hashCode()
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return book_availability == libro.book_availability && Objects.equals(id_book, libro.id_book) && Objects.equals(book_title, libro.book_title) && Objects.equals(book_author, libro.book_author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_book, book_title, book_author, book_availability);
    }

    // Método toString
    @Override
    public String toString() {
        return "Libro{" +
                "id_book='" + id_book + '\'' +
                ", book_title='" + book_title + '\'' +
                ", book_author='" + book_author + '\'' +
                ", book_availability=" + book_availability +
                '}';
    }
}
