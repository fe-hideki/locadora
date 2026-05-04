package com.example.livraria.controller;

import com.example.livraria.dto.filme.FilmeRequestDto;
import com.example.livraria.dto.filme.FilmeResponseDto;
import com.example.livraria.mapper.FilmeMapper;
import com.example.livraria.model.Filme;
import com.example.livraria.service.FilmeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
@Valid
public class FilmeController {

    private final FilmeService service;

    public FilmeController(FilmeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<FilmeResponseDto> cadastrarFilme(@RequestBody @Valid FilmeRequestDto dto){
        Filme filme = service.salvar(FilmeMapper.toEntity(dto));
        return ResponseEntity.status(201).body(FilmeMapper.toResponse(filme));
    }

    @GetMapping
    public ResponseEntity<List<FilmeResponseDto>> listarFilmes(){
        List<Filme> filmes = service.listar();
        return ResponseEntity.ok(FilmeMapper.toResponseList(filmes));
    }
}
