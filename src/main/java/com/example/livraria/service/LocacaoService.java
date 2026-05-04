package com.example.livraria.service;

import com.example.livraria.exception.*;
import com.example.livraria.model.Cliente;
import com.example.livraria.model.Filme;
import com.example.livraria.model.Locacao;
import com.example.livraria.repository.ClienteRepository;
import com.example.livraria.repository.FilmeRepository;
import com.example.livraria.repository.LocacaoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LocacaoService {

    private final LocacaoRepository locacaoRepository;
    private final FilmeRepository filmeRepository;
    private final ClienteRepository clienteRepository;

    public LocacaoService(LocacaoRepository locacaoRepository, FilmeRepository filmeRepository, ClienteRepository clienteRepository) {
        this.locacaoRepository = locacaoRepository;
        this.filmeRepository = filmeRepository;
        this.clienteRepository = clienteRepository;
    }


    public Locacao salvar(Locacao locacao) {

        Filme filme = filmeRepository.findById(locacao.getFilme().getId())
                .orElseThrow(() -> new FilmeNaoEncontradoException());

        Cliente cliente = clienteRepository.findById(locacao.getCliente().getId())
                .orElseThrow(() -> new ClienteNaoEncontradoException());

        if(locacaoRepository.existsByFilmeAndDevolvidoFalse(filme)){
            throw new FilmeJaAlugadoException();
        }

        locacao.setFilme(filme);
        locacao.setCliente(cliente);

        return locacaoRepository.save(locacao);
    }

    public List<Locacao> listar() {
        List<Locacao> locacoes = locacaoRepository.findAll();

        if (locacoes.isEmpty()){
            throw new ListaVaziaException();
        }

        return locacoes;
    }

    public Locacao devolver(Long id) {

        Locacao locacao = locacaoRepository.findById(id)
                .orElseThrow(() -> new LocacaoNaoEncontradaException());

        locacao.setDevolvido(true);
        locacao.setDataDevolucao(LocalDate.now());

        locacaoRepository.save(locacao);

        return locacao;
    }
}
