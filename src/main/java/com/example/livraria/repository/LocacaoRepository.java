package com.example.livraria.repository;

import com.example.livraria.model.Filme;
import com.example.livraria.model.Locacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LocacaoRepository extends JpaRepository<Locacao, Long> {

    boolean existsByFilmeAndDevolvidoFalse(Filme filme);
}
