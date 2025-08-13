package com.Test.Ada.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GeneradorPalabrasResponseDto {

    private List<String> palabras;
    private String algoritmoUtilizado;
    private Integer totalPalabrasGeneradas;
    private String estadisticas;
    private boolean exitoso;
    private String mensaje;

}
