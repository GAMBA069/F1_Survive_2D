package com.f1alonso;

// ...existing code...
public class SistemaPuntuacion {
    private int puntuacion;

    public SistemaPuntuacion() {
        this.puntuacion = 0;
    }

    public void sumarPuntos(int puntos) {
        if (puntos <= 0) return;
        puntuacion += puntos;
        System.out.println("SistemaPuntuacion: + " + puntos + " puntos (total: " + puntuacion + ")");
    }

    public void restarPuntos(int puntos) {
        if (puntos <= 0) return;
        puntuacion = Math.max(0, puntuacion - puntos);
        System.out.println("SistemaPuntuacion: - " + puntos + " puntos (total: " + puntuacion + ")");
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void reiniciarPuntuacion() {
        puntuacion = 0;
        System.out.println("SistemaPuntuacion: puntuación reiniciada.");
    }
}