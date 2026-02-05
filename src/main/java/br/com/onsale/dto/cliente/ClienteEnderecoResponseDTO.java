package br.com.onsale.dto.cliente;

import br.com.onsale.dto.endereco.EnderecoResponseDTO;
import br.com.onsale.model.Cliente;
import br.com.onsale.model.TipoDocumento;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ClienteEnderecoResponseDTO(UUID id,
                                         String nome,
                                         TipoDocumento tipoDocumento,
                                         String documento,
                                         LocalDateTime criacao,
                                         List<EnderecoResponseDTO> endereco) {
    public ClienteEnderecoResponseDTO(Cliente cliente) {
        this(cliente.getId(), cliente.getNome(), cliente.getTipoDocumento(), cliente.getDocumento(), cliente.getCriacao(),
                cliente.getEnderecos()
                        .stream()
                        .map(EnderecoResponseDTO::new)
                        .toList());
    }
}