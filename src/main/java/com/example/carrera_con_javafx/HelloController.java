package com.example.carrera_con_javafx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.application.Platform;

public class HelloController {

    private final int DISTANCIA_CARRERA = 100;

    private String ganador = null;

    // Variables FXML
    @FXML private ProgressBar coche1Progress;
    @FXML private ProgressBar coche2Progress;
    @FXML private ProgressBar coche3Progress;
    @FXML private Label coche1DistanciaLabel;
    @FXML private Label coche2DistanciaLabel;
    @FXML private Label coche3DistanciaLabel;
    @FXML private Label estadoCarreraLabel;
    @FXML private Button startButton;
    @FXML
    protected void iniciarCarrera() {
        // Reiniciar estado
        startButton.setDisable(true);
        ganador = null; // Reiniciar el ganador
        estadoCarreraLabel.setText("¡La carrera ha comenzado!");

        // Crear los objetos Coche
        Coche coche1 = new Coche("Rayo McQueen", DISTANCIA_CARRERA, coche1Progress, coche1DistanciaLabel, this);
        Coche coche2 = new Coche("Chick Hicks", DISTANCIA_CARRERA, coche2Progress, coche2DistanciaLabel, this);
        Coche coche3 = new Coche("El Rey", DISTANCIA_CARRERA, coche3Progress, coche3DistanciaLabel, this);

        // Iniciar hilos
        new Thread(coche1).start();
        new Thread(coche2).start();
        new Thread(coche3).start();
    }

    public synchronized void anunciarFinalizador(String nombre) {

        if (ganador == null) {
            // El primer hilo que entre aquí establece el ganador
            ganador = nombre;
            String mensaje = "¡GANADOR: " + nombre + " ha cruzado la meta primero!";

            // Actualizar la GUI
            Platform.runLater(() -> {
                estadoCarreraLabel.setText(mensaje);
                startButton.setDisable(false); // Habilitar para nueva carrera
            });
        } else {
            // Los demás hilos solo reportan su llegada
            System.out.println(nombre + " ha terminado, pero " + ganador + " ganó.");
        }
    }
}