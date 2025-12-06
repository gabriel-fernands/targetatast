package com.salesmanagement.estoque.dto;

import com.salesmanagement.estoque.entity.Movimentacao;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimentacaoResponseDTO {

    private String numeroIdentificador;
    private Integer codigoProduto;
    private String descricaoProduto;
    private Movimentacao.TipoMovimentacao tipo;
    private String descricao;
    private Integer quantidade;
    private Integer estoqueAnterior;
    private Integer estoqueAtual;
    private LocalDateTime dataHora;
}