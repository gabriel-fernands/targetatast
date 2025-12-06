package com.salesmanagement.estoque.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstoqueInicialDTO {

    @NotEmpty(message = "Lista de produtos não pode estar vazia")
    @Valid
    private List<ProdutoDTO> estoque;
}
