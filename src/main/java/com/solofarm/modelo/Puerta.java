package com.solofarm.modelo;

import java.util.List;

/** Puerta (mazmorra) con una serie de enemigos y un jefe al final. */
public class Puerta {

    private final String nombre;
    private final Rango rango;
    private final List<Enemigo> enemigos;
    private boolean despejada;

    public Puerta(String nombre, Rango rango, List<Enemigo> enemigos) {
        this.nombre = nombre;
        this.rango = rango;
        this.enemigos = enemigos;
    }

    public String getNombre() {
        return nombre;
    }

    public Rango getRango() {
        return rango;
    }

    public List<Enemigo> getEnemigos() {
        return enemigos;
    }

    public boolean isDespejada() {
        return despejada;
    }

    public void setDespejada(boolean despejada) {
        this.despejada = despejada;
    }
}
