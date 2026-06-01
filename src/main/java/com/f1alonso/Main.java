package com.f1alonso;

// ...existing code...
public class Main {
    public static void main(String[] args) {
        System.out.println("=== F1 ALONSO: CARRERA DE SUPERVIVENCIA 2D ===");
        System.out.println();

        MotorJuego motor = new MotorJuego();
        System.out.println("Estado inicial: " + motor.getEstado());
        System.out.println();

        // Iniciar partida y crear entidades
        motor.iniciarPartida();

        // Crear gestor de entradas
        GestorEntradas gestor = new GestorEntradas();

        // Movimiento 1: derecha para recoger Trofeo (Trofeo en 1,0)
        gestor.procesarComando(GestorEntradas.DERECHA, motor.getJugador());
        motor.actualizar(); // actualizar y procesar colisiones -> recoger trofeo

        // Movimiento 2: derecha, luego derecha para chocar con Neumático suelto (en 3,0)
        gestor.procesarComando(GestorEntradas.DERECHA, motor.getJugador());
        gestor.procesarComando(GestorEntradas.DERECHA, motor.getJugador());
        motor.actualizar(); // actualizar y procesar colisiones -> choque con neumático

        // Pausar partida
        motor.pausarPartida();
        // Intentar actualizar cuando está en pausa
        motor.actualizar();

        // Reanudar partida
        motor.reanudarPartida();

        // Generar guardado rápido y mostrarlo
        System.out.println();
        System.out.println("Guardado rápido:");
        System.out.println(motor.generarGuardadoRapido());
        System.out.println();

        // Forzar GAME_OVER
        motor.forzarGameOver();
        System.out.println();
        System.out.println("Estado final: " + motor.getEstado());
    }
}