package br.com.onsale.dto.venda;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record VendaCreateOrUpdateDTO(
        @NotNull(message = "Informe o cliente!")
        UUID clienteId
){
}