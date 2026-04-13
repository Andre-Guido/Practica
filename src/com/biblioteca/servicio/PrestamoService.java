package com.biblioteca.servicio;

import com.biblioteca.modelo.Libro;
import com.biblioteca.modelo.Prestamo;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PrestamoService {
    private Prestamo[] prestamos;
    private int pos = 0;

    public PrestamoService() {
        this.prestamos = new Prestamo[10];
    }

    public Prestamo[] getPrestamos(){
        return this.prestamos;
    }

    public void setPrestamos(Prestamo [] prestamos){
        this.prestamos = prestamos;
    }

    public void agregarPrestamos(Libro libro, String id_loan, LocalDateTime date_loan, LocalDateTime return_loan){
        Prestamo prestamo = new Prestamo(libro, date_loan, id_loan, return_loan);
        prestamos [pos] = prestamo;
        pos++;
    }
}
