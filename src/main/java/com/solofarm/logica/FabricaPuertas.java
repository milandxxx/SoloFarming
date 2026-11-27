package com.solofarm.logica;

import com.solofarm.modelo.Cazador;
import com.solofarm.modelo.Enemigo;
import com.solofarm.modelo.Puerta;
import com.solofarm.modelo.Rango;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Genera puertas adaptadas al rango del cazador (puede salir una de rango cercano). */
public final class FabricaPuertas {

    private static final String[] LUGARES = {
            "Mazmorra de Piedra", "Bosque Sombrio", "Cueva de Hielo", "Ruinas Antiguas",
            "Torre Abandonada", "Pantano Venenoso", "Templo Olvidado"
    };

    private FabricaPuertas() {
    }

    public static Puerta crear(Cazador cazador, Random rng) {
        // Nunca sale una puerta de rango superior al del cazador: puede ser de su
        // rango o de uno inferior.
        int indice = cazador.getRango().ordinal() - rng.nextInt(2);
        indice = Math.max(0, indice);
        Rango rango = Rango.values()[indice];

        int base = rango.getNivelMin();
        int span = Math.min(3, rango.getNivelMax() - base + 1);
        String[] nombres = nombresPara(rango);

        List<Enemigo> enemigos = new ArrayList<>();
        int cantidad = 3 + rng.nextInt(3);
        for (int i = 0; i < cantidad; i++) {
            int nivel = base + rng.nextInt(span);
            enemigos.add(new Enemigo(nombres[rng.nextInt(nombres.length)], nivel, false));
        }
        int nivelJefe = base + span - 1;
        enemigos.add(new Enemigo("Jefe " + nombres[0], nivelJefe, true));

        String lugar = LUGARES[rng.nextInt(LUGARES.length)];
        return new Puerta("Puerta " + rango.getEtiqueta() + ": " + lugar, rango, enemigos);
    }

    private static String[] nombresPara(Rango rango) {
        return switch (rango) {
            case E -> new String[]{"Goblin", "Lobo de colmillos", "Hormiga soldado"};
            case D -> new String[]{"Orco", "Elfo oscuro", "Golem de arcilla"};
            case C -> new String[]{"Orco de elite", "Arana gigante", "Caballero esqueleto"};
            case B -> new String[]{"Trol de guerra", "Hombre lagarto", "Gargola"};
            case A -> new String[]{"Demonio menor", "Bestia de sombra", "Berserker de hierro"};
            case S -> new String[]{"Dragon menor", "Senor demonio", "Coloso carmesi"};
        };
    }
}
