package com.example.livraria.dto.locacao;

import com.example.livraria.model.Cliente;
import com.example.livraria.model.Filme;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class LocacaoRequestDto {

    @NotNull
    private Long clienteId;

    @NotNull
    private Long filmeId;

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getFilmeId() {
        return filmeId;
    }

    public void setFilmeId(Long filmeId) {
        this.filmeId = filmeId;
    }


}
