package com.salesmanagement.commission.service;

import com.salesmanagement.commission.dto.ComissaoRequestDTO;
import com.salesmanagement.commission.dto.ComissaoResponseDTO;
import com.salesmanagement.commission.dto.VendaDTO;
import com.salesmanagement.commission.entity.Venda;
import com.salesmanagement.commission.exception.RegraInvalidaException;
import com.salesmanagement.commission.exception.VendaInvalidaException;
import com.salesmanagement.commission.repository.VendaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ComissaoServiceTest {

    @Mock
    private VendaRepository repository;

    @Mock
    private RegrasComissoes regra1;

    @Mock
    private RegrasComissoes regra2;

    private ComissaoService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        service = new ComissaoService(repository, List.of(regra1, regra2));
    }

    @Test
    void deveLancarExcecaoQuandoListaDeVendasForVazia() {
        ComissaoRequestDTO request = new ComissaoRequestDTO(List.of());

        assertThrows(VendaInvalidaException.class, () ->
                service.calcularComissoes(request)
        );
    }

    @Test
    void deveCalcularComissaoEAgroparPorVendedor() {

        // Mock regras
        when(regra1.seAplica(new BigDecimal("100"))).thenReturn(true);
        when(regra1.calcular(new BigDecimal("100"))).thenReturn(new BigDecimal("10"));

        when(regra2.seAplica(any())).thenReturn(false);

        ComissaoRequestDTO request = new ComissaoRequestDTO(
                List.of(
                        new VendaDTO(1L, "João", new BigDecimal("100")),
                        new VendaDTO(2L, "João", new BigDecimal("100")),
                        new VendaDTO(3L, "Maria", new BigDecimal("100"))
                )
        );


        List<ComissaoResponseDTO> resposta = service.calcularComissoes(request);

        assertEquals(2, resposta.size());

        ComissaoResponseDTO joao = resposta.stream()
                .filter(r -> r.getVendedor().equals("João"))
                .findFirst()
                .orElseThrow();

        ComissaoResponseDTO maria = resposta.stream()
                .filter(r -> r.getVendedor().equals("Maria"))
                .findFirst()
                .orElseThrow();

        assertEquals(new BigDecimal("200.00"), joao.getTotalVendas());
        assertEquals(new BigDecimal("20.00"), joao.getTotalComissao());
        assertEquals(2, joao.getQuantidadeVendas());

        assertEquals(new BigDecimal("100.00"), maria.getTotalVendas());
        assertEquals(new BigDecimal("10.00"), maria.getTotalComissao());
        assertEquals(1, maria.getQuantidadeVendas());

        // Verifica saveAll()
        ArgumentCaptor<List<Venda>> captor = ArgumentCaptor.forClass(List.class);
        verify(repository, times(1)).saveAll(captor.capture());
        assertEquals(3, captor.getValue().size());
    }

    @Test
    void deveLancarRegraInvalidaQuandoNenhumaRegraAplicar() {

        when(regra1.seAplica(any())).thenReturn(false);
        when(regra2.seAplica(any())).thenReturn(false);

        ComissaoRequestDTO request = new ComissaoRequestDTO(
                List.of(new VendaDTO(5L,"João", new BigDecimal("50")))
        );

        assertThrows(RegraInvalidaException.class, () ->
                service.calcularComissoes(request)
        );
    }

    @Test
    void deveListarVendasPorVendedor() {
        List<Venda> vendas = List.of(new Venda());
        when(repository.findByVendedor("João")).thenReturn(vendas);

        List<Venda> result = service.listarVendasPorVendedor("João");

        assertEquals(1, result.size());
        verify(repository, times(1)).findByVendedor("João");
    }

    @Test
    void deveListarTodos() {
        List<Venda> vendas = List.of(new Venda(), new Venda());
        when(repository.findAll()).thenReturn(vendas);

        List<Venda> result = service.listarTodos();

        assertEquals(2, result.size());
        verify(repository, times(1)).findAll();
    }
}
