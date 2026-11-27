package com.solofarm.logica;

import java.util.ArrayList;
import java.util.List;

/**
 * Hitos narrativos de la historia del cazador. Cada capitulo se revela al
 * alcanzar su nivel requerido, siguiendo la progresion del manhwa:
 * de cazador E debil a Monarca de las Sombras.
 */
public final class Historia {

    public record Capitulo(int nivelRequerido, String titulo, String texto) {
    }

    public static final List<Capitulo> CAPITULOS = List.of(
            new Capitulo(1, "Despertar",
                    "Ding. Eres un cazador de rango E, el mas debil de todos. "
                            + "El Sistema, una voz que solo tu puedes oir, ha reconstruido tu cuerpo. "
                            + "Tu unica ventaja es que no te rindes."),
            new Capitulo(5, "Misiones diarias",
                    "El Sistema te asigna misiones diarias. Si las ignoras, recibes castigos. "
                            + "Cada puerta que despejas te acerca a la verdad que hay tras ellas."),
            new Capitulo(10, "La Puerta Doble",
                    "Una puerta doble aparece en el centro de la ciudad y el Sistema te elige "
                            + "para entrar. Sales con vida, pero ya nadie te considera el mas debil. "
                            + "Alcanzas el rango D."),
            new Capitulo(20, "Sombras",
                    "El Sistema despierta una habilidad oculta: la extraccion de sombras. "
                            + "Los enemigos debilitados pueden convertirse en soldados que luchan a tu lado."),
            new Capitulo(30, "Cazadores de elite",
                    "Las puertas de rango C son otro nivel. Un grupo de cazadores veteranos "
                            + "reconoce tu nombre y empieza a vigilarte."),
            new Capitulo(45, "Rango B",
                    "Ahora puedes enfrentar puertas de rango B. El Sistema te advierte: "
                            + "los jefes de estas puertas no perdonan a quien se confia."),
            new Capitulo(70, "Rango A",
                    "Las grietas se abren en todo el mundo. El poder que has acumulado "
                            + "despierta algo que llevaba siglos dormido."),
            new Capitulo(100, "Monarca de las Sombras",
                    "Has alcanzado el limite de un cazador. Tu ejercito de sombras ya no es un "
                            + "secreto, y el Sistema empieza a llamarte Monarca.")
    );

    private Historia() {
    }

    /** Capitulos aun no vistos que el nivel actual ya desbloquea, en orden. */
    public static List<Capitulo> pendientes(int nivel, int vistos) {
        List<Capitulo> salida = new ArrayList<>();
        for (int i = vistos; i < CAPITULOS.size(); i++) {
            Capitulo c = CAPITULOS.get(i);
            if (nivel < c.nivelRequerido()) {
                break;
            }
            salida.add(c);
        }
        return salida;
    }
}
