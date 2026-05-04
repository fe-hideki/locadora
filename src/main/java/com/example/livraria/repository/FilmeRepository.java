package com.example.livraria.repository;

import com.example.livraria.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.lang.Long;

@Repository
public interface FilmeRepository extends JpaRepository<Filme, Long> {
}
