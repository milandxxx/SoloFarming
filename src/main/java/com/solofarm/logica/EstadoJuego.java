package com.solofarm.logica;

import com.solofarm.modelo.Cazador;
import com.solofarm.modelo.Puerta;
import com.solofarm.modelo.Sombra;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Estado completo de la partida en curso. */
public class EstadoJuego {

    private static final int PUERTAS_DISPONIBLES = 3;

    private Cazador cazador;
    private final List<Sombra> sombras = new ArrayList<>();
    private final List<Puerta> puertas = new ArrayList<>();
    private int capitulosVistos;
    private final Random rng = new Random();

    public void iniciar(Cazador nuevoCazador, List<Sombra> sombrasIniciales, int capitulos) {
        this.cazador = nuevoCazador;
        this.sombras.clear();
        this.sombras.addAll(sombrasIniciales);
        this.puertas.clear();
        this.capitulosVistos = capitulos;
    }

    public void asegurarPuertas() {
        while (puertas.size() < PUERTAS_DISPONIBLES) {
            puertas.add(FabricaPuertas.crear(cazador, rng));
        }
    }

    public void regenerarPuertas() {
        puertas.clear();
        asegurarPuertas();
    }

    public Cazador getCazador() {
        return cazador;
    }

    public List<Sombra> getSombras() {
        return sombras;
    }

    public List<Puerta> getPuertas() {
        return puertas;
    }

    public int getCapitulosVistos() {
        return capitulosVistos;
    }

    public void setCapitulosVistos(int capitulosVistos) {
        this.capitulosVistos = capitulosVistos;
    }
}
