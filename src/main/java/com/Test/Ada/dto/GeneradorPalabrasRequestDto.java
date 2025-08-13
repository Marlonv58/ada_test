package com.Test.Ada.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GeneradorPalabrasRequestDto {

    @NotNull(message = "El número de palabras es obligatorio")
    @Min(value = 1, message = "Debe generar al menos 1 palabra")
    @Max(value = 50, message = "No se pueden generar más de 50 palabras")
    private Integer numeroPalabras;

    @Min(value = 2, message = "La longitud mínima debe ser al menos 2")
    @Max(value = 15, message = "La longitud máxima no puede exceder 15")
    private Integer longitudMinima = 3;

    @Min(value = 3, message = "La longitud máxima debe ser al menos 3")
    @Max(value = 20, message = "La longitud máxima no puede exceder 20")
    private Integer longitudMaxima = 8;

    private String algoritmo = "RANDOM";

    private Boolean incluirVocales = true;
    private Boolean incluirConsonantes = true;
    private Boolean evitarRepeticiones = true;
}
