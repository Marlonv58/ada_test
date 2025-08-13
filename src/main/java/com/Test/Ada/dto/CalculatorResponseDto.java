package com.Test.Ada.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CalculatorResponseDto {

    private BigDecimal numero1;
    private BigDecimal numero2;
    private String operacion;
    private BigDecimal resultado;
    private String mensaje;
    private boolean exitoso;

}
