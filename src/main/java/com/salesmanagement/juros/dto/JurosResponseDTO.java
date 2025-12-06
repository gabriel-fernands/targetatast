package com.salesmanagement.juros.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JurosResponseDTO {

    private BigDecimal valorOriginal;
    private LocalDate dataVencimento;
    private LocalDate dataCalculo;
    private Integer diasAtraso;
    private BigDecimal taxaDiaria;
    private BigDecimal valorJuros;
    private BigDecimal valorTotal;
    private String observacao;
}
