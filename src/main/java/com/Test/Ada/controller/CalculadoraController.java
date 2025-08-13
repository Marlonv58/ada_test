package com.Test.Ada.controller;

import com.Test.Ada.dto.CalculatorRequestDto;
import com.Test.Ada.dto.CalculatorResponseDto;
import com.Test.Ada.enums.OperacionCalculadora;
import com.Test.Ada.service.CalculadoraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/calculadora")
@RequiredArgsConstructor
public class CalculadoraController {

    private final CalculadoraService calculadoraService;

    @PostMapping("/calcular")
    public ResponseEntity<CalculatorResponseDto> calcular(@Valid @RequestBody CalculatorRequestDto request) {
        CalculatorResponseDto response = calculadoraService.calcular(request);

        if (response.isExitoso()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/suma")
    public ResponseEntity<CalculatorResponseDto> suma(@RequestParam BigDecimal numero1,
                                                      @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "SUMA");
        return calcular(request);
    }

    @PostMapping("/resta")
    public ResponseEntity<CalculatorResponseDto> resta(@RequestParam BigDecimal numero1,
                                                       @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "RESTA");
        return calcular(request);
    }

    @PostMapping("/multiplicacion")
    public ResponseEntity<CalculatorResponseDto> multiplicacion(@RequestParam BigDecimal numero1,
                                                               @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "MULTIPLICACION");
        return calcular(request);
    }

    @PostMapping("/division")
    public ResponseEntity<CalculatorResponseDto> division(@RequestParam BigDecimal numero1,
                                                          @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "DIVISION");
        return calcular(request);
    }

    @PostMapping("/potencia")
    public ResponseEntity<CalculatorResponseDto> potencia(@RequestParam BigDecimal base,
                                                          @RequestParam BigDecimal exponente) {
        CalculatorRequestDto request = new CalculatorRequestDto(base, exponente, "POTENCIA");
        return calcular(request);
    }

    @PostMapping("/raiz-cuadrada")
    public ResponseEntity<CalculatorResponseDto> raizCuadrada(@RequestParam BigDecimal numero) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero, null, "RAIZ_CUADRADA");
        return calcular(request);
    }

    @PostMapping("/modulo")
    public ResponseEntity<CalculatorResponseDto> modulo(@RequestParam BigDecimal numero1,
                                                        @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "MODULO");
        return calcular(request);
    }

    @PostMapping("/porcentaje")
    public ResponseEntity<CalculatorResponseDto> porcentaje(@RequestParam BigDecimal numero,
                                                           @RequestParam BigDecimal porcentaje) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero, porcentaje, "PORCENTAJE");
        return calcular(request);
    }

    @GetMapping("/operaciones")
    public ResponseEntity<List<String>> getOperacionesDisponibles() {
        List<String> operaciones = Arrays.stream(OperacionCalculadora.values())
            .map(op -> op.getNombre() + " (" + op.getSimbolo() + ")")
            .collect(Collectors.toList());
        return ResponseEntity.ok(operaciones);
    }

    @GetMapping("/validar-operacion/{operacion}")
    public ResponseEntity<String> validarOperacion(@PathVariable String operacion) {
        try {
            OperacionCalculadora op = OperacionCalculadora.fromString(operacion);
            return ResponseEntity.ok("Operación válida: " + op.getNombre() + " (" + op.getSimbolo() + ")");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Operación no válida: " + operacion);
        }
    }
}
