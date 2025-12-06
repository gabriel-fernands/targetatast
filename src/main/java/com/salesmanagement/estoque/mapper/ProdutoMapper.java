package com.salesmanagement.estoque.mapper;


import com.salesmanagement.estoque.dto.ProdutoDTO;
import com.salesmanagement.estoque.entity.Produto;

public class ProdutoMapper {


        public static Produto toEntity(ProdutoDTO dto) {

            return Produto.builder()
                    .descricaoProduto(dto.getDescricaoProduto())
                    .codigoProduto(dto.getCodigoProduto())
                    .estoque(dto.getEstoque())
                    .build();
        }
    }




