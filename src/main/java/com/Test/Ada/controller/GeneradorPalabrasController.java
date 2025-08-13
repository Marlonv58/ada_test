package com.Test.Ada.controller;

import com.Test.Ada.dto.GeneradorPalabrasResponseDto;
import com.Test.Ada.service.GeneradorPalabrasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/generador-palabras")
@RequiredArgsConstructor
public class GeneradorPalabrasController {

    private final GeneradorPalabrasService generadorPalabrasService;


    @PostMapping("/formar-palabras")
    public ResponseEntity<GeneradorPalabrasResponseDto> formarPalabras(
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
    public ResponseEntity<Map<String, Object>> getEstadisticasCadena() {
        Map<String, Object> estadisticas = generadorPalabrasService.obtenerEstadisticasCadena();
        return ResponseEntity.ok(estadisticas);
    }
}
