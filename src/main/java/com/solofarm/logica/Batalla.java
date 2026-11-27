package com.solofarm.logica;

import com.solofarm.modelo.Atributo;
import com.solofarm.modelo.Cazador;
import com.solofarm.modelo.Enemigo;
import com.solofarm.modelo.Puerta;
import com.solofarm.modelo.Sombra;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/**
 * Combate por turnos dentro de una puerta. El cazador ataca, sus sombras
 * atacan y luego responde el enemigo. Al llegar a 15% de HP el enemigo
 * puede ser extraido como sombra.
 */
public class Batalla {

    public static final int COSTE_HABILIDAD = 15;

    private final Cazador cazador;
    private final List<Sombra> sombras;
    private final Puerta puerta;
    private final Deque<Enemigo> cola;
    private final List<String> registro = new ArrayList<>();
    private final Random rng = new Random();

    private Enemigo actual;
    private boolean terminada;
    private boolean victoria;
    private int derrotados;
    private long expGanada;
    private int sombrasExtraidas;

    public Batalla(Cazador cazador, List<Sombra> sombras, Puerta puerta) {
        this.cazador = cazador;
        this.sombras = sombras;
        this.puerta = puerta;
        this.cola = new ArrayDeque<>(puerta.getEnemigos());
        registrar("Entras en " + puerta.getNombre() + ".");
        siguiente();
    }

    public void atacar() {
        if (terminada) {
            return;
        }
        int dano = calcularDanio(cazador.ataque(), actual.getDefensa());
        if (rng.nextInt(100) < 5 + cazador.getAtributos().get(Atributo.AGILIDAD) / 2) {
            dano *= 2;
            registrar("Golpe critico!");
        }
        int real = actual.recibirDanio(dano);
        registrar("Golpeas a " + actual.getNombre() + " por " + real + " de dano.");
        turnoSombrasYEnemigo();
    }

    public void habilidad() {
        if (terminada) {
            return;
        }
        if (cazador.getMp() < COSTE_HABILIDAD) {
            registrar("No tienes suficiente mana (" + COSTE_HABILIDAD + " MP).");
            return;
        }
        cazador.gastarMp(COSTE_HABILIDAD);
        int base = cazador.ataque() * 2 + cazador.getAtributos().get(Atributo.INTELIGENCIA) * 2;
        int real = actual.recibirDanio(calcularDanio(base, actual.getDefensa()));
        registrar("Usas Golpe de Sombra e infliges " + real + " de dano.");
        turnoSombrasYEnemigo();
    }

    public boolean puedeExtraer() {
        return !terminada && actual != null
                && actual.getHp() <= actual.getMaxHp() * 0.15;
    }

    public void extraer() {
        if (!puedeExtraer()) {
            return;
        }
        int prob = 30 + cazador.getAtributos().get(Atributo.INTELIGENCIA) * 2
                - (actual.esJefe() ? 20 : 0);
        if (rng.nextInt(100) < prob) {
            Sombra sombra = Sombra.desde(actual);
            sombras.add(sombra);
            sombrasExtraidas++;
            registrar("Extraccion exitosa! " + sombra.getNombre() + " se une a tu ejercito.");
            derrotarActual();
        } else {
            registrar("La extraccion falla. " + actual.getNombre() + " sigue en pie.");
            turnoSombrasYEnemigo();
        }
    }

    public void huir() {
        if (terminada) {
            return;
        }
        terminada = true;
        victoria = false;
        registrar("Huyes de la puerta.");
    }

    private void turnoSombrasYEnemigo() {
        for (Sombra s : sombras) {
            if (actual.estaMuerto()) {
                break;
            }
            int real = actual.recibirDanio(calcularDanio(s.getAtaque(), actual.getDefensa()));
            registrar(s.getNombre() + " ataca e inflige " + real + ".");
        }
        if (actual.estaMuerto()) {
            derrotarActual();
        } else {
            turnoEnemigo();
        }
    }

    private void turnoEnemigo() {
        int dano = calcularDanio(actual.getAtaque(), cazador.defensa());
        int real = cazador.recibirDanio(dano);
        registrar(actual.getNombre() + " te golpea por " + real + ".");
        if (cazador.estaMuerto()) {
            terminada = true;
            victoria = false;
            registrar("Has caido en la puerta...");
        }
    }

    private void derrotarActual() {
        registrar(actual.getNombre() + " ha sido derrotado.");
        long recompensa = actual.getRecompensa();
        expGanada += recompensa;
        derrotados++;
        int subidas = cazador.ganarExperiencia(recompensa);
        if (subidas > 0) {
            registrar("Subiste al nivel " + cazador.getNivel() + "!");
        }
        actual = null;
        siguiente();
    }

    private void siguiente() {
        actual = cola.poll();
        if (actual == null) {
            terminada = true;
            victoria = true;
            puerta.setDespejada(true);
            registrar("La puerta ha sido despejada!");
        } else {
            registrar("Aparece " + actual.getNombre() + " (nivel " + actual.getNivel()
                    + (actual.esJefe() ? ", JEFE" : "") + ").");
        }
    }

    private int calcularDanio(int ataque, int defensa) {
        return Math.max(1, ataque - defensa + rng.nextInt(3));
    }

    private void registrar(String linea) {
        registro.add(linea);
    }

    public Cazador getCazador() {
        return cazador;
    }

    public Puerta getPuerta() {
        return puerta;
    }

    public Enemigo getActual() {
        return actual;
    }

    public List<String> getRegistro() {
        return Collections.unmodifiableList(registro);
    }

    public boolean isTerminada() {
        return terminada;
    }

    public boolean isVictoria() {
        return victoria;
    }

    public int getDerrotados() {
        return derrotados;
    }

    public long getExpGanada() {
        return expGanada;
    }

    public int getSombrasExtraidas() {
        return sombrasExtraidas;
    }
}
