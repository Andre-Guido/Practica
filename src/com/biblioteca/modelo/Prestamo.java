package com.biblioteca.modelo;

import java.time.LocalDateTime;
import java.util.Objects;

public class Prestamo {
    private Libro libro;

    public Prestamo(Libro libro) {
        this.libro = libro;
    }

    // Declaración de atributos de la clase Prestamo
    private String id_loan;
    private LocalDateTime date_loan;
    private LocalDateTime return_loan;

    // Constructor vacío.
    public Prestamo() {
    }

    // Constructor con atributos de clase.
    public Prestamo(Libro libro, LocalDateTime date_loan, String id_loan, LocalDateTime return_loan) {
        this.libro = libro;
        this.date_loan = date_loan;
        this.id_loan = id_loan;
        this.return_loan = return_loan;
    }

    // Métodos getter y setter.
    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public String getId_loan() {
        return id_loan;
    }

    public void setId_loan(String id_loan) {
        this.id_loan = id_loan;
    }

    public LocalDateTime getDate_loan() {
        return date_loan;
    }

    public void setDate_loan(LocalDateTime date_loan) {
        this.date_loan = date_loan;
    }

    public LocalDateTime getReturn_loan() {
        return return_loan;
    }

    public void setReturn_loan(LocalDateTime return_loan) {
        this.return_loan = return_loan;
    }

    // Métodos equals() y hashCode()
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Prestamo prestamo = (Prestamo) o;
        return Objects.equals(libro, prestamo.libro) && Objects.equals(id_loan, prestamo.id_loan) && Objects.equals(date_loan, prestamo.date_loan) && Objects.equals(return_loan, prestamo.return_loan);
    }

    @Override
    public int hashCode() {
        return Objects.hash(libro, id_loan, date_loan, return_loan);
    }

    // Método toString
    @Override
    public String toString() {
        return "Prestamo{" +
                "libro=" + libro +
                ", id_loan='" + id_loan + '\'' +
                ", date_loan=" + date_loan +
                ", return_loan=" + return_loan +
                '}';
    }
}
