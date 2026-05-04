package com.example.livraria.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NO_CONTENT)
public class ListaVaziaException extends RuntimeException {
    public ListaVaziaException() {
        super("A lista está vazia");
    }
}
