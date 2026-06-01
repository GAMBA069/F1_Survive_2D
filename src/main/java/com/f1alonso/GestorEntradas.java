package com.f1alonso;

// ...existing code...
public class GestorEntradas {
    public static final String ARRIBA = "ARRIBA";
    public static final String ABAJO = "ABAJO";
    public static final String IZQUIERDA = "IZQUIERDA";
    public static final String DERECHA = "DERECHA";
    public static final String ACCION = "ACCION";

    // Procesar comando y aplicar movimiento a la entidad jugador
    public void procesarComando(String comando, EntidadVideojuego jugador) {
        System.out.println("Input recibido: " + comando);
        if (jugador == null || !jugador.isActiva()) {
            System.out.println("No hay jugador activo para procesar el comando.");
            return;
        }
        switch (comando) {
            case ARRIBA:
            case ABAJO:
            case IZQUIERDA:
            case DERECHA:
                desplazarEntidad(jugador, comando);
                break;
            case ACCION:
                pulsarBotonAccion();
                break;
            default:
                System.out.println("Comando desconocido: " + comando);
        }
    }

    // Desplazar entidad según dirección simple (un paso por invocación)
    public void desplazarEntidad(EntidadVideojuego entidad, String direccion) {
        if (entidad == null) return;
        int dx = 0, dy = 0;
        switch (direccion) {
            case ARRIBA: dy = -1; break;
            case ABAJO: dy = 1; break;
            case IZQUIERDA: dx = -1; break;
            case DERECHA: dx = 1; break;
        }
        entidad.mover(dx, dy);
        System.out.println(entidad.getNombre() + " se mueve a posición (" + entidad.getX() + "," + entidad.getY() + ")");
    }

    // Acción genérica (por ejemplo usar objeto). Aquí solo simula pulsación.
    public void pulsarBotonAccion() {
        System.out.println("Botón ACCION pulsado (sin efecto en esta demo).");
    }
}