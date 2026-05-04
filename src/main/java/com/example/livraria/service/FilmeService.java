package com.example.livraria.service;

import com.example.livraria.exception.ListaVaziaException;
import com.example.livraria.model.Filme;
import com.example.livraria.repository.FilmeRepository;
import org.springframework.stereotype.Service;
import java.lang.Long;
import java.util.List;

@Service
public class FilmeService {

    private final FilmeRepository repository;


    public FilmeService(FilmeRepository repository) {
        this.repository = repository;
    }

    public Filme salvar(Filme filme) {
        return repository.save(filme);
    }

    public List<Filme> listar(){
        List<Filme> filmes = repository.findAll();

        if (filmes.isEmpty()){
            throw new ListaVaziaException();
        }

        return filmes;
    }
}
