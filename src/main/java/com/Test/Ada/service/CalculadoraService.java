package com.Test.Ada.service;

import com.Test.Ada.dto.CalculatorRequestDto;
import com.Test.Ada.dto.CalculatorResponseDto;
import com.Test.Ada.enums.OperacionCalculadora;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Service
@Slf4j
public class CalculadoraService {

    private static final int PRECISION = 10;
    private static final MathContext MATH_CONTEXT = new MathContext(PRECISION, RoundingMode.HALF_UP);

    public CalculatorResponseDto calcular(CalculatorRequestDto request) {
        try {
            if (request.getNumero1() == null) {
                return CalculatorResponseDto.builder()
                    .mensaje("El primer número es obligatorio")
                    .exitoso(false)
                    .build();
            }

            OperacionCalculadora operacion;
            try {
                operacion = OperacionCalculadora.fromString(request.getOperacion());
            } catch (IllegalArgumentException e) {
                return CalculatorResponseDto.builder()
                    .mensaje("Operación no válida: " + request.getOperacion())
                    .exitoso(false)
                    .build();
            }

            if (requiereSegundoNumero(operacion) && request.getNumero2() == null) {
                return CalculatorResponseDto.builder()
                    .mensaje("Esta operación requiere un segundo número")
                    .exitoso(false)
                    .build();
            }

            BigDecimal resultado = ejecutarOperacion(operacion, request.getNumero1(), request.getNumero2());

            // Formatear el resultado para mostrar enteros sin decimales
            BigDecimal resultadoFormateado = formatearResultado(resultado);

            log.info("Operación realizada: {} {} {} = {}",
                request.getNumero1(), operacion.getSimbolo(), request.getNumero2(), resultadoFormateado);

            return CalculatorResponseDto.builder()
                .numero1(request.getNumero1())
                .numero2(request.getNumero2())
                .operacion(operacion.getNombre())
                .resultado(resultadoFormateado)
                .exitoso(true)
                .mensaje("Operación realizada exitosamente")
                .build();

        } catch (ArithmeticException e) {
            log.error("Error aritmético: {}", e.getMessage());
            return CalculatorResponseDto.builder()
                .mensaje("Error aritmético: " + e.getMessage())
                .exitoso(false)
                .build();
        } catch (Exception e) {
            log.error("Error inesperado: {}", e.getMessage());
            return CalculatorResponseDto.builder()
                .mensaje("Error inesperado: " + e.getMessage())
                .exitoso(false)
                .build();
        }
    }

    private BigDecimal ejecutarOperacion(OperacionCalculadora operacion, BigDecimal num1, BigDecimal num2) {
        return switch (operacion) {
            case SUMA -> suma(num1, num2);
            case RESTA -> resta(num1, num2);
            case MULTIPLICACION -> multiplicacion(num1, num2);
            case DIVISION -> division(num1, num2);
            case POTENCIA -> potencia(num1, num2);
            case RAIZ_CUADRADA -> raizCuadrada(num1);
            case MODULO -> modulo(num1, num2);
            case PORCENTAJE -> porcentaje(num1, num2);
        };
    }

    private boolean requiereSegundoNumero(OperacionCalculadora operacion) {
        return operacion != OperacionCalculadora.RAIZ_CUADRADA;
    }

    private BigDecimal suma(BigDecimal a, BigDecimal b) {
        return a.add(b, MATH_CONTEXT);
    }

    private BigDecimal resta(BigDecimal a, BigDecimal b) {
        return a.subtract(b, MATH_CONTEXT);
    }

    private BigDecimal multiplicacion(BigDecimal a, BigDecimal b) {
        return a.multiply(b, MATH_CONTEXT);
    }

    private BigDecimal division(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("División por cero no permitida");
        }
        return a.divide(b, MATH_CONTEXT);
    }

    private BigDecimal potencia(BigDecimal base, BigDecimal exponente) {
        if (exponente.stripTrailingZeros().scale() <= 0) {
            int exp = exponente.intValue();
            if (exp < 0) {
                return BigDecimal.ONE.divide(base.pow(Math.abs(exp), MATH_CONTEXT), MATH_CONTEXT);
            }
            return base.pow(exp, MATH_CONTEXT);
        } else {
            double baseDouble = base.doubleValue();
            double expDouble = exponente.doubleValue();

            if (baseDouble <= 0) {
                throw new ArithmeticException("No se puede calcular potencia de números negativos o cero con exponentes decimales");
            }

            double resultado = Math.pow(baseDouble, expDouble);

            if (Double.isInfinite(resultado) || Double.isNaN(resultado)) {
                throw new ArithmeticException("Resultado de potencia fuera del rango permitido");
            }

            return BigDecimal.valueOf(resultado).round(MATH_CONTEXT);
        }
    }

    private BigDecimal raizCuadrada(BigDecimal numero) {
        if (numero.compareTo(BigDecimal.ZERO) < 0) {
            throw new ArithmeticException("No se puede calcular la raíz cuadrada de un número negativo");
        }

        if (numero.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal x = numero;
        BigDecimal dos = BigDecimal.valueOf(2);
        BigDecimal precision = BigDecimal.valueOf(0.0000000001);

        while (true) {
            BigDecimal raiz = x.add(numero.divide(x, MATH_CONTEXT)).divide(dos, MATH_CONTEXT);

            if (raiz.subtract(x).abs().compareTo(precision) < 0) {
                return raiz.round(MATH_CONTEXT);
            }
            x = raiz;
        }
    }

    private BigDecimal modulo(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Módulo por cero no permitido");
        }
        return a.remainder(b, MATH_CONTEXT);
    }

    private BigDecimal porcentaje(BigDecimal numero, BigDecimal porcentaje) {
        BigDecimal cien = BigDecimal.valueOf(100);
        return numero.multiply(porcentaje).divide(cien, MATH_CONTEXT);
    }

    private BigDecimal formatearResultado(BigDecimal resultado) {
        // Eliminar ceros al final para verificar si es un número entero
        BigDecimal sinCeros = resultado.stripTrailingZeros();

        // Si la escala es <= 0, significa que es un número entero
        if (sinCeros.scale() <= 0) {
            return sinCeros.setScale(0, RoundingMode.UNNECESSARY);
        }

        // Si no es entero, devolver el resultado original
        return resultado;
    }
}
