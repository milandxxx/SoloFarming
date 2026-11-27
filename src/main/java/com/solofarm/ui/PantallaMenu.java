package com.solofarm.ui;

import com.solofarm.Main;
import com.solofarm.logica.Guardado;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import com.solofarm.modelo.Cazador;
import java.util.ArrayList;

/** Pantalla inicial: nueva partida, continuar o salir. */
public final class PantallaMenu {

    private PantallaMenu() {
    }

    public static Parent crear() {
        Label titulo = new Label("SOLOFARM");
        titulo.getStyleClass().add("titulo-grande");
        Label subtitulo = new Label("Sistema de Cazadores  ·  inspirado en Solo Leveling");
        subtitulo.getStyleClass().add("subtitulo");

        Label ayuda = new Label("Cazador E. Sin poder. Sin rango. Con el Sistema.");
        ayuda.getStyleClass().add("subtitulo");

        javafx.scene.control.Button nueva = Ui.boton("Nueva partida", () -> {
            TextInputDialog dialogo = new TextInputDialog("Cazador");
            dialogo.setTitle("Nueva partida");
            dialogo.setHeaderText("Registra tu nombre en el Sistema");
            dialogo.setContentText("Nombre:");
            dialogo.showAndWait()
                    .map(String::trim)
                    .filter(n -> !n.isEmpty())
                    .ifPresent(n -> {
                        Main.estado().iniciar(new Cazador(n), new ArrayList<>(), 0);
                        Main.mostrarCentro();
                    });
        });

        javafx.scene.control.Button continuar = Ui.boton("Continuar", Main::continuarPartida);
        continuar.setDisable(!Guardado.existe());

        javafx.scene.control.Button salir = Ui.boton("Salir", Platform::exit);

        VBox caja = new VBox(14, titulo, subtitulo, ayuda, nueva, continuar, salir);
        caja.setAlignment(Pos.CENTER);
        caja.setMaxWidth(380);

        StackPane raiz = new StackPane(caja);
        raiz.getStyleClass().add("raiz");
        return raiz;
    }
}
