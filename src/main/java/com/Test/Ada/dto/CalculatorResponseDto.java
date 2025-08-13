package com.Test.Ada.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Respuesta de las operaciones de cálculo")
public class CalculatorResponseDto {

    @Schema(description = "Primer número utilizado en la operación", example = "10.5")
    private BigDecimal numero1;

    @Schema(description = "Segundo número utilizado en la operación", example = "5.2")
    private BigDecimal numero2;

    @Schema(description = "Tipo de operación realizada", example = "SUMA")
    private String operacion;

    @Schema(description = "Resultado de la operación", example = "15.7")
    private BigDecimal resultado;

    @Schema(description = "Mensaje descriptivo del resultado", example = "Operación realizada exitosamente")
    private String mensaje;

    @Schema(description = "Indica si la operación fue exitosa", example = "true")
    private boolean exitoso;
}
