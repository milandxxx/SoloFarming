package com.solofarm.modelo;

/**
 * Soldado extraido de un enemigo derrotado. Las sombras luchan a tu lado
 * en cada batalla y no se pierden entre puertas.
 */
public class Sombra {

    private final String nombre;
    private final int ataque;

    public Sombra(String nombre, int ataque) {
        this.nombre = nombre;
        this.ataque = ataque;
    }

    public static Sombra desde(Enemigo enemigo) {
        return new Sombra("Sombra de " + enemigo.getNombre(),
                enemigo.getAtaque() / 2 + enemigo.getNivel() / 2);
    }

    public String getNombre() {
        return nombre;
    }

    public int getAtaque() {
        return ataque;
    }
}
