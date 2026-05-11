package com.gestor.bibliotecaPRO.exception;

public class BookByIdNotFoundException extends RuntimeException {
    public BookByIdNotFoundException(Long id) {
        super("Book with id " + id + " not found");
    }
}
