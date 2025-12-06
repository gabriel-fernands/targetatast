package com.salesmanagement.commission.service;

import java.math.BigDecimal;

public interface RegrasComissoes {

    boolean seAplica(BigDecimal valor);
    BigDecimal calcular(BigDecimal valor);
}
