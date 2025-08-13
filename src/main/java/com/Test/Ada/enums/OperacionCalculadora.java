package com.Test.Ada.enums;

public enum OperacionCalculadora {
    SUMA("SUMA", "+"),
    RESTA("RESTA", "-"),
    MULTIPLICACION("MULTIPLICACION", "*"),
    DIVISION("DIVISION", "/"),
    POTENCIA("POTENCIA", "^"),
    RAIZ_CUADRADA("RAIZ_CUADRADA", "√"),
    MODULO("MODULO", "%"),
    PORCENTAJE("PORCENTAJE", "PERCENT");

    private final String nombre;
    private final String simbolo;

    OperacionCalculadora(String nombre, String simbolo) {
        this.nombre = nombre;
        this.simbolo = simbolo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public static OperacionCalculadora fromString(String operacion) {
        for (OperacionCalculadora op : OperacionCalculadora.values()) {
            if (op.nombre.equalsIgnoreCase(operacion) || op.simbolo.equals(operacion)) {
                return op;
            }
        }
        throw new IllegalArgumentException("Operación no válida: " + operacion);
    }
}
