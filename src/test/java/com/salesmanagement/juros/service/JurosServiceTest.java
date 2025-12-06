package com.salesmanagement.juros.service;

import com.salesmanagement.juros.dto.JurosRequestDTO;
import com.salesmanagement.juros.dto.JurosResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class JurosServiceTest {

    private JurosService jurosService;

    @BeforeEach
    void setup() {
        jurosService = new JurosService();
    }

    @Test
    void deveRetornarZeroJurosQuandoPagamentoNoPrazo() {
        JurosRequestDTO request = new JurosRequestDTO();
        request.setValorOriginal(new BigDecimal("1000.00"));
        request.setDataVencimento(LocalDate.now());

        JurosResponseDTO response = jurosService.calcularJuros(request);

        assertEquals(0, response.getDiasAtraso());
        assertEquals(BigDecimal.ZERO, response.getValorJuros());
        assertEquals(new BigDecimal("1000.00"), response.getValorTotal());
        assertEquals("Pagamento dentro do prazo. Sem juros.", response.getObservacao());
    }

    @Test
    void deveRetornarZeroJurosQuandoPagamentoAntesDoPrazo() {
        JurosRequestDTO request = new JurosRequestDTO();
        request.setValorOriginal(new BigDecimal("500.00"));
        request.setDataVencimento(LocalDate.now().plusDays(3));

        JurosResponseDTO response = jurosService.calcularJuros(request);

        assertEquals(0, response.getDiasAtraso());
        assertEquals(BigDecimal.ZERO, response.getValorJuros());
        assertEquals(new BigDecimal("500.00"), response.getValorTotal());
    }

    @Test
    void deveCalcularJurosParaUmDiaAtraso() {
        JurosRequestDTO request = new JurosRequestDTO();
        request.setValorOriginal(new BigDecimal("1000.00"));
        request.setDataVencimento(LocalDate.now().minusDays(1));

        JurosResponseDTO response = jurosService.calcularJuros(request);

        assertEquals(1, response.getDiasAtraso());
        assertEquals(new BigDecimal("25.00"), response.getValorJuros()); // 1000 * 0.025 * 1
        assertEquals(new BigDecimal("1025.00"), response.getValorTotal());
    }

    @Test
    void deveCalcularJurosParaDezDiasAtraso() {
        JurosRequestDTO request = new JurosRequestDTO();
        request.setValorOriginal(new BigDecimal("200.00"));
        request.setDataVencimento(LocalDate.now().minusDays(10));

        JurosResponseDTO response = jurosService.calcularJuros(request);

        assertEquals(10, response.getDiasAtraso());
        assertEquals(new BigDecimal("50.00"), response.getValorJuros()); // 200 * 0.025 * 10
        assertEquals(new BigDecimal("250.00"), response.getValorTotal());
    }

    @Test
    void deveSimularJurosParaDataEspecificaSemAtraso() {
        JurosRequestDTO request = new JurosRequestDTO();
        request.setValorOriginal(new BigDecimal("300.00"));
        request.setDataVencimento(LocalDate.of(2024, 1, 10));

        LocalDate simulacao = LocalDate.of(2024, 1, 5);

        JurosResponseDTO response = jurosService.calcularJurosParaData(request, simulacao);

        assertEquals(0, response.getDiasAtraso());
        assertEquals(BigDecimal.ZERO, response.getValorJuros());
        assertEquals(new BigDecimal("300.00"), response.getValorTotal());
    }

    @Test
    void deveSimularJurosParaDataEspecificaComAtraso() {
        JurosRequestDTO request = new JurosRequestDTO();
        request.setValorOriginal(new BigDecimal("500.00"));
        request.setDataVencimento(LocalDate.of(2024, 1, 1));

        LocalDate simulacao = LocalDate.of(2024, 1, 6); // 5 dias de atraso

        JurosResponseDTO response = jurosService.calcularJurosParaData(request, simulacao);

        assertEquals(5, response.getDiasAtraso());
        assertEquals(new BigDecimal("62.50"), response.getValorJuros()); // 500 * 0.025 * 5
        assertEquals(new BigDecimal("562.50"), response.getValorTotal());
    }
}
