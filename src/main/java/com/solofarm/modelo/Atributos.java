package com.solofarm.modelo;

/** Valores actuales de los atributos de un cazador. */
public class Atributos {

    private int fuerza;
    private int agilidad;
    private int inteligencia;
    private int vitalidad;

    public Atributos() {
        this(5, 5, 5, 5);
    }

    public Atributos(int fuerza, int agilidad, int inteligencia, int vitalidad) {
        this.fuerza = fuerza;
        this.agilidad = agilidad;
        this.inteligencia = inteligencia;
        this.vitalidad = vitalidad;
    }

    public int get(Atributo a) {
        return switch (a) {
            case FUERZA -> fuerza;
            case AGILIDAD -> agilidad;
            case INTELIGENCIA -> inteligencia;
            case VITALIDAD -> vitalidad;
        };
    }

    public void sumar(Atributo a, int cantidad) {
        switch (a) {
            case FUERZA -> fuerza += cantidad;
            case AGILIDAD -> agilidad += cantidad;
            case INTELIGENCIA -> inteligencia += cantidad;
            case VITALIDAD -> vitalidad += cantidad;
        }
    }
}
