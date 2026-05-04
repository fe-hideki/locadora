package com.example.livraria.controller;

import com.example.livraria.dto.locacao.LocacaoRequestDto;
import com.example.livraria.dto.locacao.LocacaoResponseDto;
import com.example.livraria.mapper.LocacaoMapper;
import com.example.livraria.model.Filme;
import com.example.livraria.model.Locacao;
import com.example.livraria.service.LocacaoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locacoes")
public class LocacaoController {

    private final LocacaoService service;

    public LocacaoController(LocacaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LocacaoResponseDto> alugarFilme(@RequestBody @Valid LocacaoRequestDto dto){
        Locacao locacao = service.salvar(LocacaoMapper.toEntity(dto));
        return ResponseEntity.status(201).body(LocacaoMapper.toResponse(locacao));
    }

    @GetMapping
    public ResponseEntity<List<LocacaoResponseDto>> listarLocacoes(){
        List<Locacao> locacoes = service.listar();
        return ResponseEntity.ok(LocacaoMapper.toResponseList(locacoes));
    }

    @PutMapping("/{id}/devolucao")
    public ResponseEntity<LocacaoResponseDto> devolverFilme(@PathVariable Long id){
        Locacao locacao = service.devolver(id);
        return ResponseEntity.ok(LocacaoMapper.toResponse(locacao));
    }

}
