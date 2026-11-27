package com.solofarm.logica;

import com.solofarm.modelo.Atributo;
import com.solofarm.modelo.Atributos;
import com.solofarm.modelo.Cazador;
import com.solofarm.modelo.Sombra;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/** Guarda y carga la partida en ~/.solofarm/partida.properties. */
public final class Guardado {

    private static final Path ARCHIVO =
            Path.of(System.getProperty("user.home"), ".solofarm", "partida.properties");

    private Guardado() {
    }

    public static boolean existe() {
        return Files.exists(ARCHIVO);
    }

    public static void guardar(EstadoJuego estado) throws IOException {
        Cazador c = estado.getCazador();
        Properties p = new Properties();
        p.setProperty("nombre", c.getNombre());
        p.setProperty("nivel", String.valueOf(c.getNivel()));
        p.setProperty("experiencia", String.valueOf(c.getExperiencia()));
        p.setProperty("puntos", String.valueOf(c.getPuntos()));
        for (Atributo a : Atributo.values()) {
            p.setProperty(a.name(), String.valueOf(c.getAtributos().get(a)));
        }
        p.setProperty("hp", String.valueOf(c.getHp()));
        p.setProperty("mp", String.valueOf(c.getMp()));
        p.setProperty("capitulos", String.valueOf(estado.getCapitulosVistos()));

        List<Sombra> sombras = estado.getSombras();
        p.setProperty("sombras", String.valueOf(sombras.size()));
        for (int i = 0; i < sombras.size(); i++) {
            p.setProperty("sombra." + i + ".nombre", sombras.get(i).getNombre());
            p.setProperty("sombra." + i + ".ataque", String.valueOf(sombras.get(i).getAtaque()));
        }

        Files.createDirectories(ARCHIVO.getParent());
        try (OutputStream out = Files.newOutputStream(ARCHIVO)) {
            p.store(out, "Partida SoloFarm");
        }
    }

    public static void cargar(EstadoJuego destino) throws IOException {
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(ARCHIVO)) {
            p.load(in);
        }
        try {
            Atributos at = new Atributos(
                    entero(p, Atributo.FUERZA.name(), 5),
                    entero(p, Atributo.AGILIDAD.name(), 5),
                    entero(p, Atributo.INTELIGENCIA.name(), 5),
                    entero(p, Atributo.VITALIDAD.name(), 5));
            Cazador c = new Cazador(
                    p.getProperty("nombre", "Cazador"),
                    entero(p, "nivel", 1),
                    Long.parseLong(p.getProperty("experiencia", "0")),
                    entero(p, "puntos", 0),
                    at,
                    entero(p, "hp", -1),
                    entero(p, "mp", -1));

            List<Sombra> sombras = new ArrayList<>();
            int total = entero(p, "sombras", 0);
            for (int i = 0; i < total; i++) {
                sombras.add(new Sombra(p.getProperty("sombra." + i + ".nombre", "Sombra"),
                        entero(p, "sombra." + i + ".ataque", 1)));
            }
            destino.iniciar(c, sombras, entero(p, "capitulos", 0));
        } catch (NumberFormatException ex) {
            throw new IOException("el archivo de partida esta danado", ex);
        }
    }

    private static int entero(Properties p, String clave, int porDefecto) {
        return Integer.parseInt(p.getProperty(clave, String.valueOf(porDefecto)));
    }
}
