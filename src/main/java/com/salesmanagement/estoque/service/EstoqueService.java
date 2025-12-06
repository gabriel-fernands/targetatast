package com.salesmanagement.estoque.service;

import com.salesmanagement.estoque.dto.*;
import com.salesmanagement.estoque.entity.Movimentacao;
import com.salesmanagement.estoque.entity.Movimentacao.TipoMovimentacao;
import com.salesmanagement.estoque.entity.Produto;
import com.salesmanagement.estoque.mapper.MovimentacaoMapper;
import com.salesmanagement.estoque.repository.MovimentacaoRepository;
import com.salesmanagement.estoque.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class EstoqueService {

    private final ProdutoRepository produtoRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    /**
     * Inicializa o estoque com produtos
     */
    @Transactional
    public List<Produto> inicializarEstoque(EstoqueInicialDTO dto) {
        log.info("Inicializando estoque com {} produtos", dto.getEstoque().size());

        List<Produto> produtos = dto.getEstoque().stream()
                .map(p -> {
                    if (produtoRepository.existsByCodigoProduto(p.getCodigoProduto())) {
                        throw new IllegalArgumentException(
                                "Produto com código " + p.getCodigoProduto() + " já existe");
                    }
                    return new Produto(p.getCodigoProduto(), p.getDescricaoProduto(), p.getEstoque());
                })
                .collect(Collectors.toList());

        return produtoRepository.saveAll(produtos);
    }

    /**
     * Registra uma movimentação de estoque (entrada ou saída)
     */
    @Transactional
    public MovimentacaoResponseDTO registrarMovimentacao(MovimentacaoRequestDTO request) {
        log.info("Registrando movimentação {} para produto {}", 
                request.getTipo(), request.getCodigoProduto());

        // Buscar produto
        Produto produto = produtoRepository.findByCodigoProduto(request.getCodigoProduto())
                .orElseThrow(() -> new RuntimeException(
                        "Produto com código " + request.getCodigoProduto() + " não encontrado"));

        // Validar estoque para saída
        if (request.getTipo() == TipoMovimentacao.SAIDA) {
            if (produto.getEstoque() < request.getQuantidade()) {
                throw new IllegalArgumentException(
                        "Estoque insuficiente. Disponível: " + produto.getEstoque() + 
                        ", Solicitado: " + request.getQuantidade());
            }
        }

        // Calcular novo estoque
        Integer estoqueAnterior = produto.getEstoque();
        Integer estoqueAtual;

        if (request.getTipo() == TipoMovimentacao.ENTRADA) {
            estoqueAtual = estoqueAnterior + request.getQuantidade();
        } else {
            estoqueAtual = estoqueAnterior - request.getQuantidade();
        }

        // Atualizar estoque do produto
        produto.setEstoque(estoqueAtual);
        produtoRepository.save(produto);

        // Criar movimentação
        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setNumeroIdentificador(gerarNumeroIdentificador());
        movimentacao.setProduto(produto);
        movimentacao.setTipo(request.getTipo());
        movimentacao.setQuantidade(request.getQuantidade());
        movimentacao.setDescricao(request.getDescricao());
        movimentacao.setEstoqueAnterior(estoqueAnterior);
        movimentacao.setEstoqueAtual(estoqueAtual);
        movimentacao.setDataHora(LocalDateTime.now());

        movimentacao = movimentacaoRepository.save(movimentacao);

        log.info("Movimentação {} registrada. Estoque: {} -> {}", 
                movimentacao.getNumeroIdentificador(), estoqueAnterior, estoqueAtual);

        return MovimentacaoMapper.toDTO(movimentacao);
    }

    /**
     * Lista todos os produtos
     */
    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    /**
     * Busca produto por código
     */
    public Produto buscarProdutoPorCodigo(Integer codigoProduto) {
        return produtoRepository.findByCodigoProduto(codigoProduto)
                .orElseThrow(() -> new RuntimeException(
                        "Produto com código " + codigoProduto + " não encontrado"));
    }

    /**
     * Lista movimentações de um produto
     */
    public List<MovimentacaoResponseDTO> listarMovimentacoesPorProduto(Integer codigoProduto) {
        Produto produto = buscarProdutoPorCodigo(codigoProduto);
        return movimentacaoRepository.findByProdutoOrderByDataHoraDesc(produto).stream()
                .map(d -> MovimentacaoMapper.toDTO(d))
                .collect(Collectors.toList());
    }

    /**
     * Lista todas as movimentações
     */
    public List<MovimentacaoResponseDTO> listarTodasMovimentacoes() {
        return movimentacaoRepository.findAll().stream()
                .map(d -> MovimentacaoMapper.toDTO(d))
                .collect(Collectors.toList());
    }

    /**
     * Gera número identificador único para movimentação
     */
    private String gerarNumeroIdentificador() {
        String numero;
        do {
            numero = "MOV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        } while (movimentacaoRepository.existsByNumeroIdentificador(numero));
        return numero;
    }

    /**
     * Converte entidade Movimentacao para DTO
     */

    }

