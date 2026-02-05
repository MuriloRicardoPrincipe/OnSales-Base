package br.com.onsale.service;


import br.com.onsale.dto.estoque.EstoqueCreateOrUpdateDTO;
import br.com.onsale.dto.estoque.EstoqueResponseDTO;
import br.com.onsale.exception.EstoqueKfError;
import br.com.onsale.exception.QuantidadeException;
import br.com.onsale.model.Estoque;
import br.com.onsale.model.Produto;
import br.com.onsale.repository.EstoqueRepository;
import br.com.onsale.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.retry.annotation.Backoff;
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

    public EstoqueService(ProdutoRepository produtoRepository,
            EstoqueRepository estoqueRepository)
    {
        this.produtoRepository = produtoRepository;
        this.estoqueRepository = estoqueRepository;
    }

    public List<EstoqueResponseDTO> listar(){
        return estoqueRepository.findAll().stream().map(EstoqueResponseDTO::new).toList();
    }
    @Transactional
    @KafkaListener(topics = "estoque-topic", groupId = "grupo")
    @RetryableTopic(
            backoff = @Backoff(value = 3000L),
            attempts = "5",
            autoCreateTopics = "true",
            include = Exception.class)
    public void consumirProdutoKf(@Payload Produto produto, @Header(KafkaHeaders.RECEIVED_KEY) String key, Acknowledgment acknowledgment)
    {
        try {
            System.out.println("Produto recebido: " + produto.getNome());
            System.out.println("Key (produtoId): " + key);

            Estoque estoque = new Estoque(
                    produto,
                    10,
                    LocalDateTime.now(),
                    LocalDateTime.now()
            );

            estoqueRepository.save(estoque);

            acknowledgment.acknowledge();
        } catch (EstoqueKfError e) {
            throw new EstoqueKfError("Erro ao processar mensagem enviada ->" +
                    "Produto recebido: " + produto.getNome() +
                    "Key (produtoId): " + key);
        }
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
