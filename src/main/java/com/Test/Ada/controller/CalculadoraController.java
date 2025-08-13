package com.Test.Ada.controller;

import com.Test.Ada.dto.CalculatorRequestDto;
import com.Test.Ada.dto.CalculatorResponseDto;
import com.Test.Ada.enums.OperacionCalculadora;
import com.Test.Ada.service.CalculadoraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Calculadora", description = "API para operaciones matemáticas básicas y avanzadas")
public class CalculadoraController {

    private final CalculadoraService calculadoraService;

    @PostMapping("/calcular")
    @Operation(summary = "Realizar cálculo genérico", description = "Realiza cualquier operación matemática soportada")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Operación realizada exitosamente",
                    content = @Content(schema = @Schema(implementation = CalculatorResponseDto.class))),
        @ApiResponse(responseCode = "400", description = "Error en la operación o datos inválidos")
    })
    public ResponseEntity<CalculatorResponseDto> calcular(
            @Parameter(description = "Datos de la operación a realizar", required = true)
            @Valid @RequestBody CalculatorRequestDto request) {
        CalculatorResponseDto response = calculadoraService.calcular(request);

        if (response.isExitoso()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/suma")
    @Operation(summary = "Sumar dos números", description = "Realiza la suma de dos números decimales")
    @ApiResponse(responseCode = "200", description = "Suma realizada exitosamente")
    public ResponseEntity<CalculatorResponseDto> suma(
            @Parameter(description = "Primer número", required = true) @RequestParam BigDecimal numero1,
            @Parameter(description = "Segundo número", required = true) @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "SUMA");
        return calcular(request);
    }

    @PostMapping("/resta")
    @Operation(summary = "Restar dos números", description = "Realiza la resta de dos números decimales")
    @ApiResponse(responseCode = "200", description = "Resta realizada exitosamente")
    public ResponseEntity<CalculatorResponseDto> resta(
            @Parameter(description = "Primer número (minuendo)", required = true) @RequestParam BigDecimal numero1,
            @Parameter(description = "Segundo número (sustraendo)", required = true) @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "RESTA");
        return calcular(request);
    }

    @PostMapping("/multiplicacion")
    @Operation(summary = "Multiplicar dos números", description = "Realiza la multiplicación de dos números decimales")
    @ApiResponse(responseCode = "200", description = "Multiplicación realizada exitosamente")
    public ResponseEntity<CalculatorResponseDto> multiplicacion(
            @Parameter(description = "Primer número", required = true) @RequestParam BigDecimal numero1,
            @Parameter(description = "Segundo número", required = true) @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "MULTIPLICACION");
        return calcular(request);
    }

    @PostMapping("/division")
    @Operation(summary = "Dividir dos números", description = "Realiza la división de dos números decimales")
    @ApiResponse(responseCode = "200", description = "División realizada exitosamente")
    public ResponseEntity<CalculatorResponseDto> division(
            @Parameter(description = "Numerador", required = true) @RequestParam BigDecimal numero1,
            @Parameter(description = "Denominador", required = true) @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "DIVISION");
        return calcular(request);
    }

    @PostMapping("/potencia")
    @Operation(summary = "Calcular potencia", description = "Calcula la potencia de una base elevada a un exponente")
    @ApiResponse(responseCode = "200", description = "Potencia calculada exitosamente")
    public ResponseEntity<CalculatorResponseDto> potencia(
            @Parameter(description = "Base", required = true) @RequestParam BigDecimal base,
            @Parameter(description = "Exponente", required = true) @RequestParam BigDecimal exponente) {
        CalculatorRequestDto request = new CalculatorRequestDto(base, exponente, "POTENCIA");
        return calcular(request);
    }

    @PostMapping("/raiz-cuadrada")
    @Operation(summary = "Calcular raíz cuadrada", description = "Calcula la raíz cuadrada de un número")
    @ApiResponse(responseCode = "200", description = "Raíz cuadrada calculada exitosamente")
    public ResponseEntity<CalculatorResponseDto> raizCuadrada(
            @Parameter(description = "Número del cual se desea calcular la raíz cuadrada", required = true)
            @RequestParam BigDecimal numero) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero, null, "RAIZ_CUADRADA");
        return calcular(request);
    }

    @PostMapping("/modulo")
    @Operation(summary = "Calcular módulo", description = "Calcula el módulo (resto) de la división de dos números")
    @ApiResponse(responseCode = "200", description = "Módulo calculado exitosamente")
    public ResponseEntity<CalculatorResponseDto> modulo(
            @Parameter(description = "Dividendo", required = true) @RequestParam BigDecimal numero1,
            @Parameter(description = "Divisor", required = true) @RequestParam BigDecimal numero2) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero1, numero2, "MODULO");
        return calcular(request);
    }

    @PostMapping("/porcentaje")
    @Operation(summary = "Calcular porcentaje", description = "Calcula el porcentaje de un número respecto a otro")
    @ApiResponse(responseCode = "200", description = "Porcentaje calculado exitosamente")
    public ResponseEntity<CalculatorResponseDto> porcentaje(
            @Parameter(description = "Número del cual se desea calcular el porcentaje", required = true) @RequestParam BigDecimal numero,
            @Parameter(description = "Porcentaje a calcular", required = true) @RequestParam BigDecimal porcentaje) {
        CalculatorRequestDto request = new CalculatorRequestDto(numero, porcentaje, "PORCENTAJE");
        return calcular(request);
    }

    @GetMapping("/operaciones")
    @Operation(summary = "Obtener operaciones disponibles", description = "Devuelve una lista de las operaciones matemáticas disponibles en la calculadora")
    public ResponseEntity<List<String>> getOperacionesDisponibles() {
        List<String> operaciones = Arrays.stream(OperacionCalculadora.values())
            .map(op -> op.getNombre() + " (" + op.getSimbolo() + ")")
            .collect(Collectors.toList());
        return ResponseEntity.ok(operaciones);
    }

    @GetMapping("/validar-operacion/{operacion}")
    @Operation(summary = "Validar operación", description = "Verifica si una operación es válida y devuelve su descripción")
    public ResponseEntity<String> validarOperacion(
            @Parameter(description = "Nombre de la operación a validar", required = true) @PathVariable String operacion) {
        try {
            OperacionCalculadora op = OperacionCalculadora.fromString(operacion);
            return ResponseEntity.ok("Operación válida: " + op.getNombre() + " (" + op.getSimbolo() + ")");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Operación no válida: " + operacion);
        }
    }
}
