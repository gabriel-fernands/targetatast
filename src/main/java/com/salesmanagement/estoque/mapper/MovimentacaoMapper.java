package com.salesmanagement.estoque.mapper;

import com.salesmanagement.estoque.dto.MovimentacaoResponseDTO;
import com.salesmanagement.estoque.entity.Movimentacao;

public class MovimentacaoMapper {


        public static MovimentacaoResponseDTO toDTO(Movimentacao entity) {

            return MovimentacaoResponseDTO.builder()
                    .numeroIdentificador(entity.getNumeroIdentificador())
                    .codigoProduto(entity.getProduto().getCodigoProduto())
                    .descricaoProduto(entity.getProduto().getDescricaoProduto())
                    .tipo(entity.getTipo())
                    .descricao(entity.getDescricao())
                    .quantidade(entity.getQuantidade())
                    .dataHora(entity.getDataHora())
                    .estoqueAnterior(entity.getEstoqueAnterior())
                    .estoqueAtual(entity.getEstoqueAtual())
                    .build();
        }
    }



