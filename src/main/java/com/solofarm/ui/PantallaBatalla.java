package com.solofarm.ui;

import com.solofarm.Main;
import com.solofarm.logica.Batalla;
import com.solofarm.modelo.Cazador;
import com.solofarm.modelo.Enemigo;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/** Pantalla de combate por turnos dentro de una puerta. */
public final class PantallaBatalla {

    private final Batalla batalla;
    private final BorderPane raiz = new BorderPane();
    private final Label enemigoLabel = new Label();
    private final ProgressBar barraEnemigo = new ProgressBar(0);
    private final Label cazadorLabel = new Label();
    private final ProgressBar barraCazador = new ProgressBar(0);
    private final TextArea registro = new TextArea();
    private final Button atacar;
    private final Button habilidad;
    private final Button extraer;
    private final Button huir;

    public PantallaBatalla(Batalla batalla) {
        this.batalla = batalla;

        atacar = Ui.boton("Atacar", () -> accion(batalla::atacar));
        habilidad = Ui.boton("Golpe de Sombra (" + Batalla.COSTE_HABILIDAD + " MP)",
                () -> accion(batalla::habilidad));
        extraer = Ui.boton("Extraer sombra", () -> accion(batalla::extraer));
        huir = Ui.boton("Huir", () -> accion(batalla::huir));

        barraEnemigo.setMaxWidth(Double.MAX_VALUE);
        barraCazador.setMaxWidth(Double.MAX_VALUE);

        VBox cabecera = new VBox(8, enemigoLabel, barraEnemigo);
        VBox pie = new VBox(8, cazadorLabel, barraCazador,
                new HBox(10, atacar, habilidad, extraer, huir));
        for (Button b : new Button[]{atacar, habilidad, extraer, huir}) {
            HBox.setHgrow(b, javafx.scene.layout.Priority.ALWAYS);
        }

        registro.setEditable(false);
        registro.setWrapText(true);

        raiz.getStyleClass().add("raiz");
        raiz.setPadding(new Insets(16));
        raiz.setTop(Ui.panel("Enemigo", cabecera));
        raiz.setCenter(Ui.panel("Registro de combate", registro));
        raiz.setBottom(Ui.panel("Tu cazador", pie));
        BorderPane.setMargin(raiz.getCenter(), new Insets(12, 0, 12, 0));

        refrescar();
    }

    public Parent getRaiz() {
        return raiz;
    }

    private void accion(Runnable r) {
        if (batalla.isTerminada()) {
            return;
        }
        r.run();
        refrescar();
        if (batalla.isTerminada()) {
            Main.finalizarBatalla(batalla);
        }
    }

    private void refrescar() {
        Cazador c = batalla.getCazador();
        Enemigo e = batalla.getActual();
        if (e != null) {
            enemigoLabel.setText(e.getNombre() + "  ·  nivel " + e.getNivel()
                    + (e.esJefe() ? "  ·  JEFE" : ""));
            barraEnemigo.setProgress((double) e.getHp() / e.getMaxHp());
        } else {
            enemigoLabel.setText("Sin enemigos");
            barraEnemigo.setProgress(0);
        }
        cazadorLabel.setText(c.getNombre() + "  ·  HP " + c.getHp() + " / " + c.maxHp()
                + "  ·  MP " + c.getMp() + " / " + c.maxMp());
        barraCazador.setProgress((double) c.getHp() / c.maxHp());

        registro.setText(String.join("\n", batalla.getRegistro()));
        registro.setScrollTop(Double.MAX_VALUE);

        boolean fin = batalla.isTerminada();
        atacar.setDisable(fin);
        habilidad.setDisable(fin);
        huir.setDisable(fin);
        extraer.setDisable(fin || !batalla.puedeExtraer());
    }
}
