package com.solofarm.modelo;

/**
 * El jugador: un cazador con nivel, experiencia, atributos, HP y MP.
 */
public class Cazador {

    private final String nombre;
    private int nivel;
    private long experiencia;
    private int puntos;
    private final Atributos atributos;
    private int hp;
    private int mp;

    /** Cazador nuevo: nivel 1, 5 puntos iniciales y HP/MP al maximo. */
    public Cazador(String nombre) {
        this(nombre, 1, 0, 5, new Atributos(), -1, -1);
    }

    /** Cazador cargado de partida. Un HP o MP negativo significa "al maximo". */
    public Cazador(String nombre, int nivel, long experiencia, int puntos,
                   Atributos atributos, int hp, int mp) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.puntos = puntos;
        this.atributos = atributos;
        this.hp = hp < 0 ? maxHp() : Math.min(hp, maxHp());
        this.mp = mp < 0 ? maxMp() : Math.min(mp, maxMp());
    }

    public int maxHp() {
        return 100 + atributos.get(Atributo.VITALIDAD) * 10 + nivel * 5;
    }

    public int maxMp() {
        return 40 + atributos.get(Atributo.INTELIGENCIA) * 6;
    }

    public int ataque() {
        return atributos.get(Atributo.FUERZA) * 2 + nivel;
    }

    public int defensa() {
        return atributos.get(Atributo.VITALIDAD) + nivel / 2;
    }

    public long expParaSubir() {
        return 40L + (long) nivel * nivel * 8;
    }

    /** Suma experiencia y sube de nivel si corresponde. Devuelve cuantos niveles subio. */
    public int ganarExperiencia(long cantidad) {
        experiencia += cantidad;
        int subidas = 0;
        while (experiencia >= expParaSubir()) {
            experiencia -= expParaSubir();
            nivel++;
            puntos += 3;
            subidas++;
            hp = maxHp();
            mp = maxMp();
        }
        return subidas;
    }

    public boolean asignar(Atributo a) {
        if (puntos <= 0) {
            return false;
        }
        atributos.sumar(a, 1);
        puntos--;
        return true;
    }

    /** Aplica dano y devuelve el dano recibido realmente. */
    public int recibirDanio(int dano) {
        int antes = hp;
        hp = Math.max(0, hp - dano);
        return antes - hp;
    }

    public void gastarMp(int cantidad) {
        mp = Math.max(0, mp - cantidad);
    }

    public boolean estaMuerto() {
        return hp <= 0;
    }

    public void descansar() {
        hp = maxHp();
        mp = maxMp();
    }

    /** Tras caer en una puerta, el Sistema devuelve al cazador con un cuarto de su HP. */
    public void revivir() {
        hp = Math.max(1, maxHp() / 4);
    }

    public Rango getRango() {
        return Rango.segunNivel(nivel);
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public long getExperiencia() {
        return experiencia;
    }

    public int getPuntos() {
        return puntos;
    }

    public Atributos getAtributos() {
        return atributos;
    }

    public int getHp() {
        return hp;
    }

    public int getMp() {
        return mp;
    }
}
