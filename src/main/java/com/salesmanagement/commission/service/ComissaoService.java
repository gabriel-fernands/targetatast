package com.salesmanagement.commission.service;

import com.salesmanagement.commission.dto.ComissaoRequestDTO;
import com.salesmanagement.commission.dto.ComissaoResponseDTO;
import com.salesmanagement.commission.dto.VendaDTO;
import com.salesmanagement.commission.entity.Venda;
import com.salesmanagement.commission.exception.RegraInvalidaException;
import com.salesmanagement.commission.exception.VendaInvalidaException;
import com.salesmanagement.commission.mapper.VendasMapper;
import com.salesmanagement.commission.repository.VendaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ComissaoService {

    private final VendaRepository repository;
    private final List<RegrasComissoes> regras;

    public ComissaoService(VendaRepository repository, List<RegrasComissoes> regras) {
        this.repository = repository;
        this.regras = regras;
    }

    private  BigDecimal calcular(BigDecimal valor){
        for (RegrasComissoes regra : regras) {
            if (regra.seAplica(valor)) {
                return regra.calcular(valor);
            }
        }
        throw new RegraInvalidaException("Nenhuma regra de comissão aplicável encontrada para o valor: " + valor);

    }


    @Transactional
    public List<ComissaoResponseDTO> calcularComissoes(ComissaoRequestDTO request) {

        if (request.getVendas() == null || request.getVendas().isEmpty()) {
            throw new VendaInvalidaException("Nenhuma venda enviada");
        }

        log.info("Calculando comissões para {} vendas", request.getVendas().size());

        repository.saveAll(
                request.getVendas().stream()
                        .map(VendasMapper::toEntity)
                        .toList()
        );

        return request.getVendas().stream()
                .collect(Collectors.groupingBy(VendaDTO::getVendedor))
                .entrySet()
                .stream()
                .map(entry -> {

                    BigDecimal totalVendas = entry.getValue().stream()
                            .map(VendaDTO::getValor)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    BigDecimal totalComissao = entry.getValue().stream()
                            .map(v -> calcular(v.getValor()))
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    return new ComissaoResponseDTO(
                            entry.getKey(),
                            totalVendas.setScale(2, RoundingMode.HALF_UP),
                            totalComissao.setScale(2, RoundingMode.HALF_UP),
                            entry.getValue().size()
                    );
                })
                .toList();
    }

    public List<Venda> listarVendasPorVendedor(String vendedor){
        return repository.findByVendedor(vendedor);
    }

    public List<Venda> listarTodos(){
        return repository.findAll();
    }
}
