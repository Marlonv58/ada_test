package com.Test.Ada.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Respuesta del generador de palabras aleatorias")
public class GeneradorPalabrasResponseDto {

    @Schema(description = "Lista de palabras generadas", example = "[\"hello\", \"world\", \"java\", \"spring\", \"code\"]")
    private List<String> palabras;

    @Schema(description = "Algoritmo utilizado para la generación", example = "ALEATORIO_SCRABBLE")
    private String algoritmoUtilizado;

    @Schema(description = "Número total de palabras generadas", example = "5")
    private Integer totalPalabrasGeneradas;

    @Schema(description = "Estadísticas del proceso de generación", example = "Palabras generadas: 5 | Longitud promedio: 4.2 | Letras consumidas del inventario")
    private String estadisticas;

    @Schema(description = "Indica si la generación fue exitosa", example = "true")
    private boolean exitoso;

    @Schema(description = "Mensaje descriptivo del resultado", example = "Palabras generadas aleatoriamente con inventario consumible")
    private String mensaje;
}
