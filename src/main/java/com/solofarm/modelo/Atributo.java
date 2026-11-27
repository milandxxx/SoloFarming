package com.solofarm.modelo;

/** Atributos que el cazador mejora al subir de nivel. */
public enum Atributo {
    FUERZA("Fuerza"),
    AGILIDAD("Agilidad"),
    INTELIGENCIA("Inteligencia"),
    VITALIDAD("Vitalidad");

    private final String etiqueta;

    Atributo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
