package com.salesmanagement.juros.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JurosRequestDTO {

    @NotNull(message = "Valor original é obrigatório")
    @Positive(message = "Valor deve ser positivo")
    private BigDecimal valorOriginal;

    @NotNull(message = "Data de vencimento é obrigatória")
    @PastOrPresent(message = "Data de vencimento não pode ser futura")
    private LocalDate dataVencimento;
}
