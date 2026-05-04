package com.example.livraria.dto.filme;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@Valid
public class FilmeRequestDto {

    @NotBlank
    private String titulo;

    @NotBlank
    private String genero;

    @NotBlank
    private String diretor;

    public FilmeRequestDto(String titulo, String genero, String diretor) {
        this.titulo = titulo;
        this.genero = genero;
        this.diretor = diretor;
    }

    public FilmeRequestDto() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }
}
