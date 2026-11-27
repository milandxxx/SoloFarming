package com.solofarm.ui;

import com.solofarm.Main;
import com.solofarm.logica.EstadoJuego;
import com.solofarm.logica.Historia;
import com.solofarm.modelo.Atributo;
import com.solofarm.modelo.Cazador;
import com.solofarm.modelo.Puerta;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/** Centro de cazadores: estado, atributos, puertas, cronica y acciones. */
public final class PantallaCentro {

    private PantallaCentro() {
    }

    public static Parent crear(EstadoJuego estado) {
        estado.asegurarPuertas();
        Cazador c = estado.getCazador();

        Label nombre = Ui.titulo(c.getNombre() + "  ·  Rango " + c.getRango().getEtiqueta());

        ProgressBar barraXp = new ProgressBar((double) c.getExperiencia() / c.expParaSubir());
        barraXp.setMaxWidth(Double.MAX_VALUE);

        VBox estadoPanel = Ui.panel("Estado",
                Ui.etiqueta("Nivel " + c.getNivel()),
                Ui.etiqueta("XP " + c.getExperiencia() + " / " + c.expParaSubir()),
                barraXp,
                Ui.etiqueta("HP " + c.getHp() + " / " + c.maxHp()),
                Ui.etiqueta("MP " + c.getMp() + " / " + c.maxMp()),
                Ui.etiqueta("Ataque " + c.ataque() + "   Defensa " + c.defensa()),
                Ui.etiqueta("Sombras: " + estado.getSombras().size()));

        VBox listaAtributos = new VBox(6);
        listaAtributos.getChildren().add(Ui.etiqueta("Puntos disponibles: " + c.getPuntos()));
        for (Atributo a : Atributo.values()) {
            Button mas = Ui.boton("+", () -> {
                c.asignar(a);
                Main.mostrarCentro();
            });
            mas.setMaxWidth(Region.USE_PREF_SIZE);
            mas.setDisable(c.getPuntos() <= 0);
            Label valor = Ui.etiqueta(a.getEtiqueta() + ": " + c.getAtributos().get(a));
            HBox fila = new HBox(10, valor, mas);
            fila.setAlignment(Pos.CENTER_LEFT);
            listaAtributos.getChildren().add(fila);
        }
        VBox atributosPanel = Ui.panel("Atributos", listaAtributos);

        VBox listaPuertas = new VBox(8);
        for (Puerta p : estado.getPuertas()) {
            Label info = Ui.etiqueta(p.getNombre() + "  ·  " + p.getEnemigos().size()
                    + " enemigos (con jefe)");
            HBox.setHgrow(info, Priority.ALWAYS);
            Button entrar = Ui.boton("Entrar", () -> Main.iniciarBatalla(p));
            entrar.setMaxWidth(Region.USE_PREF_SIZE);
            HBox fila = new HBox(10, info, entrar);
            fila.setAlignment(Pos.CENTER_LEFT);
            listaPuertas.getChildren().add(fila);
        }
        VBox puertasPanel = Ui.panel("Puertas disponibles", listaPuertas);

        Button descansar = Ui.boton("Descansar", () -> {
            c.descansar();
            Main.guardarPartida(false);
            Main.mostrarCentro();
        });
        Button regenerar = Ui.boton("Buscar nuevas puertas", () -> {
            estado.regenerarPuertas();
            Main.mostrarCentro();
        });
        Button guardar = Ui.boton("Guardar", () -> Main.guardarPartida(true));
        Button menu = Ui.boton("Menu principal", Main::mostrarMenu);
        HBox acciones = new HBox(10, descansar, regenerar, guardar, menu);

        StringBuilder crono = new StringBuilder();
        int vistos = Math.min(estado.getCapitulosVistos(), Historia.CAPITULOS.size());
        for (Historia.Capitulo cap : Historia.CAPITULOS.subList(0, vistos)) {
            crono.append(cap.titulo()).append("\n").append(cap.texto()).append("\n\n");
        }
        TextArea areaCronica = new TextArea(crono.length() == 0
                ? "Aun no hay cronicas. Sube de nivel para descubrir la historia."
                : crono.toString());
        areaCronica.setEditable(false);
        areaCronica.setWrapText(true);
        VBox cronicaPanel = Ui.panel("Cronica del Sistema", areaCronica);
        VBox.setVgrow(areaCronica, Priority.ALWAYS);

        VBox izquierda = new VBox(14, estadoPanel, atributosPanel);
        izquierda.setPrefWidth(280);
        VBox derecha = new VBox(14, cronicaPanel);
        derecha.setPrefWidth(300);
        VBox.setVgrow(cronicaPanel, Priority.ALWAYS);

        BorderPane raiz = new BorderPane();
        raiz.getStyleClass().add("raiz");
        raiz.setPadding(new Insets(16));
        raiz.setTop(new VBox(10, nombre, acciones));
        raiz.setLeft(izquierda);
        raiz.setCenter(puertasPanel);
        raiz.setRight(derecha);
        BorderPane.setMargin(puertasPanel, new Insets(0, 14, 0, 14));
        return raiz;
    }
}
