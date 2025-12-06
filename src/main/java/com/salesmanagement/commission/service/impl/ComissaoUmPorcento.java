package com.salesmanagement.commission.service.impl;

import com.salesmanagement.commission.service.RegrasComissoes;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ComissaoUmPorcento implements RegrasComissoes {
    @Override
    public boolean seAplica(BigDecimal valor) {
        return valor.compareTo(BigDecimal.valueOf(100)) >= 0
                && valor.compareTo(BigDecimal.valueOf(500)) < 0;
    }

    @Override
    public BigDecimal calcular(BigDecimal valor) {
        return valor.multiply(BigDecimal.valueOf(0.01));
    }
}
