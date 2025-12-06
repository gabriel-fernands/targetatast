package com.salesmanagement.estoque.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProdutoDTO {

    private Integer codigoProduto;
    private String descricaoProduto;
    private Integer estoque;
}
