package com.salesmanagement.commission.controller;

import com.salesmanagement.commission.dto.ComissaoRequestDTO;
import com.salesmanagement.commission.dto.ComissaoResponseDTO;
import com.salesmanagement.commission.entity.Venda;
import com.salesmanagement.commission.service.ComissaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comissoes")
@RequiredArgsConstructor
@Tag(name = "Comissões", description = "Endpoints para cálculo de comissões de vendedores")
public class ComissaoController {

    private final ComissaoService comissaoService;

    @PostMapping("/calcular")
    @Operation(summary = "Calcular comissões", 
               description = "Calcula as comissões de vendedores baseado nas vendas fornecidas")
    public ResponseEntity<List<ComissaoResponseDTO>> calcularComissoes(
            @Valid @RequestBody ComissaoRequestDTO request) {
        List<ComissaoResponseDTO> resultado = comissaoService.calcularComissoes(request);
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/vendas")
    @Operation(summary = "Listar todas as vendas", 
               description = "Retorna todas as vendas registradas no sistema")
    public ResponseEntity<List<Venda>> listarTodasVendas() {
        List<Venda> vendas = comissaoService.listarTodos();
        return ResponseEntity.ok(vendas);
    }

    @GetMapping("/vendas/{vendedor}")
    @Operation(summary = "Listar vendas por vendedor", 
               description = "Retorna todas as vendas de um vendedor específico")
    public ResponseEntity<List<Venda>> listarVendasPorVendedor(
            @PathVariable String vendedor) {
        List<Venda> vendas = comissaoService.listarVendasPorVendedor(vendedor);
        return ResponseEntity.ok(vendas);
    }
}
