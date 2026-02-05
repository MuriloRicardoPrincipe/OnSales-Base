package br.com.onsale.service;


import br.com.onsale.dto.estoque.EstoqueCreateOrUpdateDTO;
import br.com.onsale.dto.estoque.EstoqueResponseDTO;
import br.com.onsale.exception.QuantidadeException;
import br.com.onsale.model.Estoque;
import br.com.onsale.repository.EstoqueRepository;
import br.com.onsale.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class EstoqueService {

    @Autowired
    private EstoqueRepository estoqueRepository;
    @Autowired
    private ProdutoRepository produtoRepository;

    public List<EstoqueResponseDTO> listar(){
        return estoqueRepository.findAll().stream().map(EstoqueResponseDTO::new).toList();
    }

    @Transactional
    public EstoqueResponseDTO criar(EstoqueCreateOrUpdateDTO dto){

        var produto = produtoRepository.findById(dto.produtoId())
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));

        if(dto.quantidade() < 0){
            throw new QuantidadeException("Quantidade invalida, validar quantidade em estoque!");
        }

        Estoque estoque = new Estoque(
                produto,
                dto.quantidade(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        estoqueRepository.save(estoque);

        return new EstoqueResponseDTO(
                estoque.getId(),
                estoque.getProduto().getId(),
                estoque.getQuantidade(),
                estoque.getCriacao(),
                estoque.getAtualizado()
        );
    }

    @Transactional
    public EstoqueResponseDTO atualizar(UUID id, EstoqueCreateOrUpdateDTO dto){

        var estoque = estoqueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Estoque não encontrado"));

        var produto = produtoRepository.findById(dto.produtoId())
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));

        estoque.AtualizacaoEstoque(
                produto,
                dto.quantidade(),
                LocalDateTime.now()
        );

        return new EstoqueResponseDTO(
                estoque.getId(),
                estoque.getProduto().getId(),
                estoque.getQuantidade(),
                estoque.getCriacao(),
                estoque.getAtualizado()
        );
    }

    public void excluir(UUID id) {
        var estoque = estoqueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Estoque não encontrado"));
        estoqueRepository.delete(estoque);

    }


}
