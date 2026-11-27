package com.solofarm.ui;

import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** Utilidades de construccion de componentes comunes. */
public final class Ui {

    private Ui() {
    }

    public static Button boton(String texto, Runnable accion) {
        Button b = new Button(texto);
        b.getStyleClass().add("boton");
        b.setMaxWidth(Double.MAX_VALUE);
        b.setOnAction(e -> accion.run());
        return b;
    }

    public static Label titulo(String texto) {
        Label l = new Label(texto);
        l.getStyleClass().add("titulo");
        return l;
    }

    public static Label etiqueta(String texto) {
        Label l = new Label(texto);
        l.setWrapText(true);
        return l;
    }

    public static VBox panel(String titulo, Node... hijos) {
        VBox v = new VBox(8);
        v.getStyleClass().add("panel");
        v.getChildren().add(titulo(titulo));
        v.getChildren().addAll(hijos);
        return v;
    }

    /** Muestra un aviso del Sistema y espera a que se cierre. */
    public static void aviso(String cabecera, String mensaje) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Sistema");
        a.setHeaderText(cabecera);
        a.setContentText(mensaje);
        a.showAndWait();
    }
}
