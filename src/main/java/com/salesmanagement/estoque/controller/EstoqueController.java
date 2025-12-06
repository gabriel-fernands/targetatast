package com.salesmanagement.estoque.controller;

import com.salesmanagement.estoque.dto.EstoqueInicialDTO;
import com.salesmanagement.estoque.dto.MovimentacaoRequestDTO;
import com.salesmanagement.estoque.dto.MovimentacaoResponseDTO;
import com.salesmanagement.estoque.entity.Produto;
import com.salesmanagement.estoque.service.EstoqueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estoque")
@RequiredArgsConstructor
@Tag(name = "Estoque", description = "Endpoints para gerenciamento de estoque e movimentações")
public class EstoqueController {

    private final EstoqueService estoqueService;

    @PostMapping("/inicializar")
    @Operation(summary = "Inicializar estoque", 
               description = "Inicializa o estoque com uma lista de produtos")
    public ResponseEntity<List<Produto>> inicializarEstoque(
            @Valid @RequestBody EstoqueInicialDTO dto) {
        List<Produto> produtos = estoqueService.inicializarEstoque(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produtos);
    }

    @PostMapping("/movimentacao")
    @Operation(summary = "Registrar movimentação", 
               description = "Registra uma movimentação de entrada ou saída de estoque")
    public ResponseEntity<MovimentacaoResponseDTO> registrarMovimentacao(
            @Valid @RequestBody MovimentacaoRequestDTO request) {
        MovimentacaoResponseDTO response = estoqueService.registrarMovimentacao(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/produtos")
    @Operation(summary = "Listar produtos", 
               description = "Retorna todos os produtos cadastrados")
    public ResponseEntity<List<Produto>> listarProdutos() {
        List<Produto> produtos = estoqueService.listarProdutos();
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/produtos/{codigoProduto}")
    @Operation(summary = "Buscar produto", 
               description = "Retorna um produto específico pelo código")
    public ResponseEntity<Produto> buscarProduto(
            @PathVariable Integer codigoProduto) {
        Produto produto = estoqueService.buscarProdutoPorCodigo(codigoProduto);
        return ResponseEntity.ok(produto);
    }

    @GetMapping("/movimentacoes")
    @Operation(summary = "Listar todas as movimentações", 
               description = "Retorna todas as movimentações registradas")
    public ResponseEntity<List<MovimentacaoResponseDTO>> listarTodasMovimentacoes() {
        List<MovimentacaoResponseDTO> movimentacoes = estoqueService.listarTodasMovimentacoes();
        return ResponseEntity.ok(movimentacoes);
    }

    @GetMapping("/movimentacoes/{codigoProduto}")
    @Operation(summary = "Listar movimentações por produto", 
               description = "Retorna todas as movimentações de um produto específico")
    public ResponseEntity<List<MovimentacaoResponseDTO>> listarMovimentacoesPorProduto(
            @PathVariable Integer codigoProduto) {
        List<MovimentacaoResponseDTO> movimentacoes = 
                estoqueService.listarMovimentacoesPorProduto(codigoProduto);
        return ResponseEntity.ok(movimentacoes);
    }
}
