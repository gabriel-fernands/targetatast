package com.salesmanagement.juros.controller;

import com.salesmanagement.juros.dto.JurosRequestDTO;
import com.salesmanagement.juros.dto.JurosResponseDTO;
import com.salesmanagement.juros.service.JurosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/juros")
@RequiredArgsConstructor
@Tag(name = "Juros", description = "Endpoints para cálculo de juros por atraso")
public class JurosController {

    private final JurosService jurosService;

    @PostMapping("/calcular")
    @Operation(summary = "Calcular juros", 
               description = "Calcula o valor dos juros baseado na data de vencimento e data atual")
    public ResponseEntity<JurosResponseDTO> calcularJuros(
            @Valid @RequestBody JurosRequestDTO request) {
        JurosResponseDTO response = jurosService.calcularJuros(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/simular")
    @Operation(summary = "Simular juros para data específica", 
               description = "Calcula o valor dos juros para uma data específica (simulação)")
    public ResponseEntity<JurosResponseDTO> simularJuros(
            @Valid @RequestBody JurosRequestDTO request,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataSimulacao) {
        JurosResponseDTO response = jurosService.calcularJurosParaData(request, dataSimulacao);
        return ResponseEntity.ok(response);
    }
}
