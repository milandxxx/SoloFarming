package com.solofarm.modelo;

/**
 * Rangos de cazador (E a S). Cada rango define el nivel minimo y maximo
 * del cazador y el nivel de los enemigos de sus puertas.
 */
public enum Rango {
    E("E", 1, 9, "#9aa0a6"),
    D("D", 10, 24, "#4caf50"),
    C("C", 25, 44, "#2196f3"),
    B("B", 45, 69, "#ab47bc"),
    A("A", 70, 99, "#ff9800"),
    S("S", 100, 200, "#f44336");

    private final String etiqueta;
    private final int nivelMin;
    private final int nivelMax;
    private final String color;

    Rango(String etiqueta, int nivelMin, int nivelMax, String color) {
        this.etiqueta = etiqueta;
        this.nivelMin = nivelMin;
        this.nivelMax = nivelMax;
        this.color = color;
    }

    public static Rango segunNivel(int nivel) {
        for (Rango r : values()) {
            if (nivel <= r.nivelMax) {
                return r;
            }
        }
        return S;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public int getNivelMin() {
        return nivelMin;
    }

    public int getNivelMax() {
        return nivelMax;
    }

    public String getColor() {
        return color;
    }
}
