package br.com.onsale.dto.cliente;

import br.com.onsale.model.Cliente;
import br.com.onsale.model.TipoDocumento;

import java.time.LocalDateTime;
import java.util.UUID;

public record ClienteResponseDTO(UUID id,
                                 String nome,
                                 TipoDocumento tipoDocumento,
                                 String documento,
                                 LocalDateTime criacao ) {

    public ClienteResponseDTO(Cliente cliente) {
        this(cliente.getId(), cliente.getNome(), cliente.getTipoDocumento(), cliente.getDocumento(), cliente.getCriacao());
    }
}