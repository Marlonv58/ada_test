package com.Test.Ada.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Datos de entrada para realizar operaciones de cálculo")
public class CalculatorRequestDto {

    @NotNull(message = "El primer número es obligatorio")
    @Schema(description = "Primer número de la operación", example = "10.5", required = true)
    private BigDecimal numero1;

    @Schema(description = "Segundo número de la operación (opcional para operaciones unarias como raíz cuadrada)", example = "5.2")
    private BigDecimal numero2;

    @NotNull(message = "La operación es obligatoria")
    @Schema(description = "Tipo de operación a realizar", example = "SUMA",
            allowableValues = {"SUMA", "RESTA", "MULTIPLICACION", "DIVISION", "POTENCIA", "RAIZ_CUADRADA", "MODULO", "PORCENTAJE"},
            required = true)
    private String operacion;
}
