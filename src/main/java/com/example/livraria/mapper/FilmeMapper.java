package com.example.livraria.mapper;

import com.example.livraria.dto.filme.FilmeRequestDto;
import com.example.livraria.dto.filme.FilmeResponseDto;
import com.example.livraria.model.Filme;

import java.util.List;

public class FilmeMapper {

    public static Filme toEntity(FilmeRequestDto request){

        return new Filme(
                request.getTitulo(),
                request.getGenero(),
                request.getDiretor()
        );
    }

    public static FilmeResponseDto toResponse(Filme entity){
        return new FilmeResponseDto(
                entity.getId(),
                entity.getTitulo(),
                entity.getGenero(),
                entity.getDiretor()
        );
    }

    public static List<FilmeResponseDto> toResponseList(List<Filme> filmes){
        return filmes.stream()
                .map(FilmeMapper::toResponse)
                .toList();
    }
}
