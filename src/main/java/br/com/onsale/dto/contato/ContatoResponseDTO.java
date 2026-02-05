package br.com.onsale.dto.contato;

import br.com.onsale.model.Contato;

import java.util.UUID;

public record ContatoResponseDTO(
        UUID id,
        UUID clienteId,
        String telefone,
        String email,
        String celular
){
    public ContatoResponseDTO(Contato contato){
        this(contato.getId(),
                contato.getCliente().getId(),
                contato.getTelefone(),
                contato.getEmail(),
                contato.getCelular());
    }
}