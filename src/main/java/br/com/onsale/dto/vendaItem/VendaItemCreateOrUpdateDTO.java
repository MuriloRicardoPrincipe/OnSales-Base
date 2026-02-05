package br.com.onsale.dto.vendaItem;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record VendaItemCreateOrUpdateDTO(
        @NotNull(message = "Informe a Venda!")
        UUID vendaId,
        @NotNull(message = "Informe o Produto!")
        UUID produtoId,

        @NotNull(message = "Quantidades maiores que 0!")
        @Positive
        Integer quantidade
){

}