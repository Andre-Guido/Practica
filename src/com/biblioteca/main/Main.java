package com.biblioteca.main;

import com.biblioteca.servicio.UsuarioService;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        UsuarioService users = new UsuarioService();
        int control;
        String id_user, id_book, id_loan, book_author, book_title, username, user_email;
        LocalDate date_loan, return_loan;
        Boolean book_availability;
    }
}
