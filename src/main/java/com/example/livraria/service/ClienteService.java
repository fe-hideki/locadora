package com.example.livraria.service;

import com.example.livraria.exception.ListaVaziaException;
import com.example.livraria.model.Cliente;
import com.example.livraria.model.Filme;
import com.example.livraria.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente salvar(Cliente cliente) {
        return repository.save(cliente);
    }

    public List<Cliente> listar() {
        List<Cliente> clientes = repository.findAll();

        if (clientes.isEmpty()){
            throw new ListaVaziaException();
        }

        return clientes;
    }
}
