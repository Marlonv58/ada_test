package com.Test.Ada.controller;

import com.Test.Ada.dto.GeneradorPalabrasResponseDto;
import com.Test.Ada.service.GeneradorPalabrasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/generador-palabras")
@RequiredArgsConstructor
@Tag(name = "Generador de Palabras", description = "API para generación aleatoria de palabras usando inventario de letras tipo Scrabble")
public class GeneradorPalabrasController {

    private final GeneradorPalabrasService generadorPalabrasService;

    @PostMapping("/formar-palabras")
    @Operation(summary = "Generar palabras aleatorias", description = "Genera palabras aleatorias consumiendo letras de un inventario global estilo Scrabble")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Palabras generadas exitosamente",
                    content = @Content(schema = @Schema(implementation = GeneradorPalabrasResponseDto.class))),
        @ApiResponse(responseCode = "400", description = "Error al generar palabras o parámetros inválidos")
    })
    public ResponseEntity<GeneradorPalabrasResponseDto> formarPalabras(
            @Parameter(description = "Número de palabras a generar (1-200)", example = "5")
            @RequestParam(defaultValue = "5") Integer numeroPalabras) {

        GeneradorPalabrasResponseDto response = generadorPalabrasService
                .generarPalabrasDesdeCaracteres(numeroPalabras);

        if (response.isExitoso()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/estadisticas")
    @Operation(summary = "Obtener estadísticas del inventario", description = "Devuelve estadísticas sobre el inventario de letras disponible y el diccionario")
    @ApiResponse(responseCode = "200", description = "Estadísticas obtenidas exitosamente")
    public ResponseEntity<Map<String, Object>> getEstadisticasCadena() {
        Map<String, Object> estadisticas = generadorPalabrasService.obtenerEstadisticasCadena();
        return ResponseEntity.ok(estadisticas);
    }
}
