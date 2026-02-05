package br.com.onsale.service;


import br.com.onsale.dto.contato.ContatoCreateOrUpdateDTO;
import br.com.onsale.dto.contato.ContatoResponseDTO;
import br.com.onsale.model.Contato;
import br.com.onsale.repository.ClienteRepository;
import br.com.onsale.repository.ContatoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ContatoService {

    @Autowired
    private ContatoRepository contatoRepository;

    @Autowired
    ClienteRepository clienteRepository;

    public List<ContatoResponseDTO> listaContato(){
        return contatoRepository.findAll().stream().map(ContatoResponseDTO::new).toList();
    }

    public ContatoResponseDTO cadastrarContato(ContatoCreateOrUpdateDTO dto){

        var cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));

        Contato contato = new Contato(
                cliente,
                dto.telefone(),
                dto.email(),
                dto.celular()
        );

        contatoRepository.save(contato);

        return new ContatoResponseDTO(
                contato.getId(),
                contato.getCliente().getId(),
                contato.getTelefone(),
                contato.getEmail(),
                contato.getCelular()
        );
    }


    public Contato atualizar(UUID id, ContatoCreateOrUpdateDTO dto){

        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contato não encontrado"));

        var cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));

        contato.atualizarContato(cliente, dto.telefone(), dto.email(), dto.celular());

        return contato;
    }

    public void excluir (UUID id){
        var contato = contatoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Contato não encontrado"));

        contatoRepository.delete(contato);
    }
}
