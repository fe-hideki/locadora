package com.example.livraria.mapper;

import com.example.livraria.dto.cliente.ClienteRequestDto;
import com.example.livraria.dto.cliente.ClienteResponseDto;
import com.example.livraria.dto.filme.FilmeRequestDto;
import com.example.livraria.dto.filme.FilmeResponseDto;
import com.example.livraria.model.Cliente;
import com.example.livraria.model.Filme;

import java.util.List;

public class ClienteMapper {
    public static Cliente toEntity(ClienteRequestDto request){

        return new Cliente(
                request.getNome(),
                request.getEmail()
        );
    }

    public static ClienteResponseDto toResponse(Cliente entity){
        return new ClienteResponseDto(
                entity.getId(),
                entity.getNome(),
                entity.getEmail()
        );
    }

    public static List<ClienteResponseDto> toResponseList(List<Cliente> clientes){
        return clientes.stream()
                .map(ClienteMapper::toResponse)
                .toList();
    }
}
