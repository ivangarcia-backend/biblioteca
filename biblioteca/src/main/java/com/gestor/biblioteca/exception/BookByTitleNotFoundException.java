package com.gestor.bibliotecaPRO.exception;

public class BookByTitleNotFoundException extends RuntimeException {
    public BookByTitleNotFoundException(String title) {
        super("Book with title " + title + " not found");
    }
}
