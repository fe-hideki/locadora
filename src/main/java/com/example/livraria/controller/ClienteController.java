package com.example.livraria.controller;

import com.example.livraria.dto.cliente.ClienteRequestDto;
import com.example.livraria.dto.cliente.ClienteResponseDto;
import com.example.livraria.mapper.ClienteMapper;
import com.example.livraria.model.Cliente;
import com.example.livraria.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDto> cadastrarCliente(@RequestBody @Valid ClienteRequestDto dto){
        Cliente cliente = service.salvar(ClienteMapper.toEntity(dto));
        return ResponseEntity.status(201).body(ClienteMapper.toResponse(cliente));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDto>> listarClientes(){
        List<Cliente> clientes = service.listar();
        return ResponseEntity.ok(ClienteMapper.toResponseList(clientes));
    }
}
