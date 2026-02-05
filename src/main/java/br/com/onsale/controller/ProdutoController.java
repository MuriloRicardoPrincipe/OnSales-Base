package br.com.onsale.controller;


import br.com.onsale.dto.produto.ProdutoCreateOrUpdateDTO;
import br.com.onsale.dto.produto.ProdutoResponseDTO;
import br.com.onsale.repository.ProdutoRepository;
import br.com.onsale.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/produto")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> buscar (){
        List<ProdutoResponseDTO> produtos = produtoService.listar();
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhe(@PathVariable UUID id){
        var produto = produtoRepository.getReferenceById(id);
        return ResponseEntity.ok( new ProdutoResponseDTO(produto));
    }

    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> criar(@RequestBody @Valid ProdutoCreateOrUpdateDTO dto){

        ProdutoResponseDTO produto = produtoService.criar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(produto);

    }

    @PutMapping("/{id}")
    public ResponseEntity atualizar(@PathVariable UUID id, @RequestBody @Valid ProdutoCreateOrUpdateDTO dto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(produtoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable UUID id) {
        produtoService.excluir(id);
    }
}
