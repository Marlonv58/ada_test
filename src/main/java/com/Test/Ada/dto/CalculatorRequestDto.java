package com.Test.Ada.dto;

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
public class CalculatorRequestDto {

    @NotNull(message = "El primer número es obligatorio")
    private BigDecimal numero1;

    private BigDecimal numero2;

    @NotNull(message = "La operación es obligatoria")
    private String operacion;
}
