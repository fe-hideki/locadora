package com.example.livraria.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class FilmeJaAlugadoException extends RuntimeException {
    public FilmeJaAlugadoException() {
        super("Filme já está alugado!");
    }
}
