package com.example.livraria.mapper;

import com.example.livraria.dto.filme.FilmeRequestDto;
import com.example.livraria.dto.filme.FilmeResponseDto;
import com.example.livraria.dto.locacao.LocacaoRequestDto;
import com.example.livraria.dto.locacao.LocacaoResponseDto;
import com.example.livraria.model.Cliente;
import com.example.livraria.model.Filme;
import com.example.livraria.model.Locacao;

import java.util.List;

public class LocacaoMapper {
    public static Locacao toEntity(LocacaoRequestDto request){

        Filme filme = new Filme();
        filme.setId(request.getFilmeId());

        Cliente cliente = new Cliente();
        cliente.setId(request.getClienteId());

        return new Locacao(
                cliente,
                filme
        );
    }

    public static LocacaoResponseDto toResponse(Locacao entity){

        LocacaoResponseDto.LocacaoFilme filme = new LocacaoResponseDto.LocacaoFilme(
                entity.getFilme().getId(),
                entity.getFilme().getTitulo(),
                entity.getFilme().getGenero(),
                entity.getFilme().getDiretor()
        );

        LocacaoResponseDto.LocacaoCliente cliente = new LocacaoResponseDto.LocacaoCliente(
                entity.getCliente().getId(),
                entity.getCliente().getNome(),
                entity.getCliente().getEmail()
        );

        return new LocacaoResponseDto(
                entity.getId(),
                cliente,
                filme,
                entity.getDataLocacao(),
                entity.getDataDevolucao(),
                entity.getDevolvido()
        );
    }

    public static List<LocacaoResponseDto> toResponseList(List<Locacao> locacoes){
        return locacoes.stream()
                .map(LocacaoMapper::toResponse)
                .toList();
    }
}
