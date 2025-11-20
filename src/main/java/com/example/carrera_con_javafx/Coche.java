package com.example.carrera_con_javafx;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class Coche implements Runnable {

    private final String nombre;
    private final int distanciaTotal;
    private int distanciaRecorrida;
    private final ProgressBar progressBar;
    private final Label distanciaLabel;
    private final HelloController controller;

    // Constructor con el ProgressBar
    public Coche(String nombre, int distanciaTotal, ProgressBar progressBar, Label distanciaLabel, HelloController controller) {
        this.nombre = nombre;
        this.distanciaTotal = distanciaTotal;
        this.distanciaRecorrida = 0;
        this.progressBar = progressBar;
        this.distanciaLabel = distanciaLabel;
        this.controller = controller;
    }

    @Override
    public void run() {
        System.out.println(nombre + " ha iniciado la carrera.");

        while (distanciaRecorrida < distanciaTotal) {

            int avance = (int) (Math.random() * 10) + 1;
            distanciaRecorrida += avance;

            if (distanciaRecorrida > distanciaTotal) {
                distanciaRecorrida = distanciaTotal;
            }

            final double progresoActual = (double) distanciaRecorrida / distanciaTotal;
            final String textoDistancia = distanciaRecorrida + " / " + distanciaTotal;

            Platform.runLater(() -> {
                progressBar.setProgress(progresoActual);
                distanciaLabel.setText(textoDistancia);
            });

            // Pausa para simular el tiempo de avance
            try {
                long tiempoPausa = (long) (Math.random() * 400) + 100;
                Thread.sleep(tiempoPausa);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        controller.anunciarFinalizador(nombre);

        System.out.println("****** ¡META! " + nombre + " ha terminado. ******");
    }
}