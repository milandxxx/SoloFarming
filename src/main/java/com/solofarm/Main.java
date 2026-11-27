package com.solofarm;

import com.solofarm.logica.Guardado;
import com.solofarm.logica.Batalla;
import com.solofarm.logica.Historia;
import com.solofarm.logica.EstadoJuego;
import com.solofarm.modelo.Puerta;
import com.solofarm.ui.PantallaBatalla;
import com.solofarm.ui.PantallaCentro;
import com.solofarm.ui.PantallaMenu;
import com.solofarm.ui.Ui;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

/**
 * Punto de entrada de SoloFarm. Controla la navegacion entre pantallas.
 */
public class Main extends Application {

    private static Stage escenario;
    private static final EstadoJuego estado = new EstadoJuego();

    public static EstadoJuego estado() {
        return estado;
    }

    @Override
    public void start(Stage primario) {
        escenario = primario;
        escenario.setTitle("SoloFarm - Sistema de Cazadores");
        escenario.setMinWidth(960);
        escenario.setMinHeight(640);
        mostrarMenu();
        escenario.show();
    }

    private static void setRaiz(Parent raiz) {
        Scene escena = escenario.getScene();
        if (escena == null) {
            escena = new Scene(raiz, 1100, 680);
            escena.getStylesheets().add(Main.class.getResource("/estilo.css").toExternalForm());
            escenario.setScene(escena);
        } else {
            escena.setRoot(raiz);
        }
    }

    public static void mostrarMenu() {
        setRaiz(PantallaMenu.crear());
    }

    /** Muestra el centro de cazadores y avisa de los capitulos de historia pendientes. */
    public static void mostrarCentro() {
        List<Historia.Capitulo> nuevos = Historia.pendientes(
                estado.getCazador().getNivel(), estado.getCapitulosVistos());
        if (!nuevos.isEmpty()) {
            estado.setCapitulosVistos(estado.getCapitulosVistos() + nuevos.size());
            for (Historia.Capitulo c : nuevos) {
                Ui.aviso(c.titulo(), c.texto());
            }
            guardarPartida(false);
        }
        setRaiz(PantallaCentro.crear(estado));
    }

    public static void iniciarBatalla(Puerta puerta) {
        Batalla batalla = new Batalla(estado.getCazador(), estado.getSombras(), puerta);
        setRaiz(new PantallaBatalla(batalla).getRaiz());
    }

    /** Cierra la batalla, aplica sus consecuencias y vuelve al centro. */
    public static void finalizarBatalla(Batalla batalla) {
        String resumen;
        if (batalla.isVictoria()) {
            estado.getPuertas().remove(batalla.getPuerta());
            resumen = "Puerta despejada.\nEnemigos derrotados: " + batalla.getDerrotados()
                    + "\nXP ganada: " + batalla.getExpGanada()
                    + "\nSombras extraidas: " + batalla.getSombrasExtraidas();
        } else if (batalla.getCazador().estaMuerto()) {
            batalla.getCazador().revivir();
            resumen = "Has caido en la puerta. El Sistema te devuelve con HP parcial ("
                    + batalla.getCazador().getHp() + ").";
        } else {
            resumen = "Huiste de la puerta. Podras volver a intentarlo.";
        }
        guardarPartida(false);
        Ui.aviso(batalla.isVictoria() ? "Victoria" : "Fin de la batalla", resumen);
        mostrarCentro();
    }

    public static void guardarPartida(boolean avisar) {
        try {
            Guardado.guardar(estado);
            if (avisar) {
                Ui.aviso("Guardado", "Partida guardada correctamente.");
            }
        } catch (IOException ex) {
            Ui.aviso("Error", "No se pudo guardar la partida: " + ex.getMessage());
        }
    }

    public static void continuarPartida() {
        try {
            Guardado.cargar(estado);
            mostrarCentro();
        } catch (IOException ex) {
            Ui.aviso("Error", "No se pudo cargar la partida: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
