package com.salesmanagement.juros.service;

import com.salesmanagement.juros.dto.JurosRequestDTO;
import com.salesmanagement.juros.dto.JurosResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
@Slf4j
public class JurosService {

    private static final BigDecimal TAXA_JUROS_DIARIA = new BigDecimal("0.025"); // 2,5% ao dia

    /**
     * Calcula o valor dos juros baseado na data de vencimento
     * Regra: Multa de 2,5% ao dia sobre o valor original
     */
    public JurosResponseDTO calcularJuros(JurosRequestDTO request) {
        LocalDate dataVencimento = request.getDataVencimento();
        LocalDate dataCalculo = LocalDate.now();
        BigDecimal valorOriginal = request.getValorOriginal();

        log.info("Calculando juros - Valor: R$ {}, Vencimento: {}, Data Cálculo: {}",
                valorOriginal, dataVencimento, dataCalculo);

        // Calcular dias de atraso
        long diasAtraso = ChronoUnit.DAYS.between(dataVencimento, dataCalculo);

        JurosResponseDTO response = new JurosResponseDTO();
        response.setValorOriginal(valorOriginal);
        response.setDataVencimento(dataVencimento);
        response.setDataCalculo(dataCalculo);
        response.setTaxaDiaria(TAXA_JUROS_DIARIA);

        // Se não há atraso, não há juros
        if (diasAtraso <= 0) {
            response.setDiasAtraso(0);
            response.setValorJuros(BigDecimal.ZERO);
            response.setValorTotal(valorOriginal.setScale(2, RoundingMode.HALF_UP));
            response.setObservacao("Pagamento dentro do prazo. Sem juros.");
            
            log.info("Sem atraso - Valor total: R$ {}", response.getValorTotal());
            return response;
        }

        // Calcular juros: valor * taxa * dias
        BigDecimal valorJuros = valorOriginal
                .multiply(TAXA_JUROS_DIARIA)
                .multiply(new BigDecimal(diasAtraso))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal valorTotal = valorOriginal.add(valorJuros).setScale(2, RoundingMode.HALF_UP);

        response.setDiasAtraso((int) diasAtraso);
        response.setValorJuros(valorJuros);
        response.setValorTotal(valorTotal);
        response.setObservacao(
                String.format("Pagamento em atraso. Juros de 2,5%% ao dia aplicados sobre %d dia(s).", 
                        diasAtraso)
        );

        log.info("Com atraso - Dias: {}, Juros: R$ {}, Total: R$ {}", 
                diasAtraso, valorJuros, valorTotal);

        return response;
    }

    /**
     * Calcula juros para uma data específica (simulação)
     */
    public JurosResponseDTO calcularJurosParaData(JurosRequestDTO request, LocalDate dataSimulacao) {
        LocalDate dataVencimento = request.getDataVencimento();
        BigDecimal valorOriginal = request.getValorOriginal();

        log.info("Simulando juros para data {} - Valor: R$ {}, Vencimento: {}",
                dataSimulacao, valorOriginal, dataVencimento);

        // Calcular dias de atraso
        long diasAtraso = ChronoUnit.DAYS.between(dataVencimento, dataSimulacao);

        JurosResponseDTO response = new JurosResponseDTO();
        response.setValorOriginal(valorOriginal);
        response.setDataVencimento(dataVencimento);
        response.setDataCalculo(dataSimulacao);
        response.setTaxaDiaria(TAXA_JUROS_DIARIA);

        // Se não há atraso, não há juros
        if (diasAtraso <= 0) {
            response.setDiasAtraso(0);
            response.setValorJuros(BigDecimal.ZERO);
            response.setValorTotal(valorOriginal.setScale(2, RoundingMode.HALF_UP));
            response.setObservacao("Simulação: Pagamento dentro do prazo. Sem juros.");
            return response;
        }

        // Calcular juros
        BigDecimal valorJuros = valorOriginal
                .multiply(TAXA_JUROS_DIARIA)
                .multiply(new BigDecimal(diasAtraso))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal valorTotal = valorOriginal.add(valorJuros).setScale(2, RoundingMode.HALF_UP);

        response.setDiasAtraso((int) diasAtraso);
        response.setValorJuros(valorJuros);
        response.setValorTotal(valorTotal);
        response.setObservacao(
                String.format("Simulação: Juros de 2,5%% ao dia aplicados sobre %d dia(s).", 
                        diasAtraso)
        );

        log.info("Simulação - Dias: {}, Juros: R$ {}, Total: R$ {}", 
                diasAtraso, valorJuros, valorTotal);

        return response;
    }
}
