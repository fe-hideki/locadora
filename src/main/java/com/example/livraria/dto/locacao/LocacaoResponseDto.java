package com.example.livraria.dto.locacao;

import com.example.livraria.dto.cliente.ClienteRequestDto;
import com.example.livraria.model.Cliente;
import com.example.livraria.model.Filme;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.time.LocalDate;

public class LocacaoResponseDto {

    private Long id;
    private LocacaoCliente cliente;
    private LocacaoFilme filme;
    private LocalDate dataLocacao;
    private LocalDate dataDevolucao;
    private Boolean devolvido;

    public LocacaoResponseDto(Long id, LocacaoCliente cliente, LocacaoFilme filme, LocalDate dataLocacao, LocalDate dataDevolucao, Boolean devolvido) {
        this.id = id;
        this.cliente = cliente;
        this.filme = filme;
        this.dataLocacao = dataLocacao;
        this.dataDevolucao = dataDevolucao;
        this.devolvido = devolvido;
    }

    public LocacaoResponseDto() {
    }

    public static class LocacaoCliente{
        private Long id;
        private String nome;
        private String email;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public LocacaoCliente(Long id, String nome, String email) {
            this.id = id;
            this.nome = nome;
            this.email = email;
        }
    }

    public static class LocacaoFilme{
        private Long id;
        private String titulo;
        private String genero;
        private String diretor;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitulo() {
            return titulo;
        }

        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public String getGenero() {
            return genero;
        }

        public void setGenero(String genero) {
            this.genero = genero;
        }

        public String getDiretor() {
            return diretor;
        }

        public void setDiretor(String diretor) {
            this.diretor = diretor;
        }

        public LocacaoFilme(Long id, String titulo, String genero, String diretor) {
            this.id = id;
            this.titulo = titulo;
            this.genero = genero;
            this.diretor = diretor;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocacaoCliente getCliente() {
        return cliente;
    }

    public void setCliente(LocacaoCliente cliente) {
        this.cliente = cliente;
    }

    public LocacaoFilme getFilme() {
        return filme;
    }

    public void setFilme(LocacaoFilme filme) {
        this.filme = filme;
    }

    public LocalDate getDataLocacao() {
        return dataLocacao;
    }

    public void setDataLocacao(LocalDate dataLocacao) {
        this.dataLocacao = dataLocacao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public Boolean getDevolvido() {
        return devolvido;
    }

    public void setDevolvido(Boolean devolvido) {
        this.devolvido = devolvido;
    }
}
