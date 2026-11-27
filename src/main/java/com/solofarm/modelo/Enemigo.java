package com.solofarm.modelo;

/** Criatura de una puerta. Los jefes son mas fuertes y dan mas recompensa. */
public class Enemigo {

    private final String nombre;
    private final int nivel;
    private final boolean jefe;
    private final int maxHp;
    private int hp;
    private final int ataque;
    private final int defensa;
    private final long recompensa;

    public Enemigo(String nombre, int nivel, boolean jefe) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.jefe = jefe;
        this.maxHp = (25 + nivel * 10) * (jefe ? 3 : 1);
        this.hp = maxHp;
        this.ataque = (int) ((4 + nivel * 2) * (jefe ? 1.5 : 1));
        this.defensa = 1 + nivel / 2 + (jefe ? 3 : 0);
        this.recompensa = (long) (8 + nivel * 4) * (jefe ? 5 : 1);
    }

    /** Aplica dano y devuelve el dano real. */
    public int recibirDanio(int dano) {
        int real = Math.min(hp, dano);
        hp -= real;
        return real;
    }

    public boolean estaMuerto() {
        return hp <= 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean esJefe() {
        return jefe;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getHp() {
        return hp;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public long getRecompensa() {
        return recompensa;
    }
}
