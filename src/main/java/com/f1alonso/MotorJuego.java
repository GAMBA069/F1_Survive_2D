package com.f1alonso;

import java.util.ArrayList;
import java.util.Iterator;

// ...existing code...
public class MotorJuego {
    // Estados y tipos como constantes para evitar magic strings
    public static final String ESTADO_MENU = "MENU";
    public static final String ESTADO_JUGANDO = "JUGANDO";
    public static final String ESTADO_PAUSA = "PAUSA";
    public static final String ESTADO_GAME_OVER = "GAME_OVER";

    public static final String TIPO_JUGADOR = "JUGADOR";
    public static final String TIPO_OBSTACULO = "OBSTACULO";
    public static final String TIPO_PREMIO = "PREMIO";
    public static final String TIPO_BONUS = "BONUS";

    private String estado;
    private ArrayList<EntidadVideojuego> entidades;
    private EntidadVideojuego jugador;
    private SistemaPuntuacion sistemaPuntuacion;

    public MotorJuego() {
        this.estado = ESTADO_MENU;
        this.entidades = new ArrayList<>();
        this.sistemaPuntuacion = new SistemaPuntuacion();
        this.jugador = null;
    }

    public void iniciarPartida() {
        System.out.println("Iniciando carrera...");
        this.estado = ESTADO_JUGANDO;
        sistemaPuntuacion.reiniciarPuntuacion();
        entidades.clear();

        // Crear jugador: Fernando Alonso
        jugador = new EntidadVideojuego("Fernando Alonso", TIPO_JUGADOR, 0, 0, 1, 1, 100, "alonso.png", true);
        agregarEntidad(jugador);

        // Añadir premiso, bonus y obstáculos
        agregarEntidad(new EntidadVideojuego("Trofeo", TIPO_PREMIO, 1, 0, 1, 1, 0, "trofeo.png", true));
        agregarEntidad(new EntidadVideojuego("Estrella de velocidad", TIPO_BONUS, 2, 0, 1, 1, 0, "estrella.png", true));
        agregarEntidad(new EntidadVideojuego("Neumático suelto", TIPO_OBSTACULO, 3, 0, 1, 1, 0, "neumatico.png", true));
        agregarEntidad(new EntidadVideojuego("Mancha de aceite", TIPO_OBSTACULO, 4, 1, 1, 1, 0, "aceite.png", true));

        System.out.println("Estado actual: " + estado);
    }

    public void pausarPartida() {
        if (ESTADO_JUGANDO.equals(estado)) {
            estado = ESTADO_PAUSA;
            System.out.println("Partida pausada.");
        } else {
            System.out.println("No se puede pausar si no está en estado JUGANDO.");
        }
    }

    public void reanudarPartida() {
        if (ESTADO_PAUSA.equals(estado)) {
            estado = ESTADO_JUGANDO;
            System.out.println("Partida reanudada.");
        } else {
            System.out.println("No se puede reanudar si no está en estado PAUSA.");
        }
    }

    public void forzarGameOver() {
        estado = ESTADO_GAME_OVER;
        System.out.println("Estado cambiado a GAME_OVER");
    }

    // Actualizar el estado del juego (paso único)
    public void actualizar() {
        System.out.println();
        System.out.println("Actualizando juego...");
        if (!ESTADO_JUGANDO.equals(estado)) {
            System.out.println("No se puede actualizar porque el juego no está en estado JUGANDO.");
            return;
        }

        // Mostrar entidades activas
        for (EntidadVideojuego e : entidades) {
            if (e.isActiva()) {
                System.out.println("Entidad activa: " + e.getNombre() + " | Tipo: " + e.getTipo() + " | Posición: (" + e.getX() + "," + e.getY() + ")");
            }
        }

        // Comprobar colisiones y consecuencias
        comprobarColisiones();

        // Eliminar entidades inactivas de la lista
        eliminarEntidadesInactivas();

        // Mostrar puntuación y energía
        System.out.println();
        System.out.println("Puntuación actual: " + sistemaPuntuacion.getPuntuacion());
        if (jugador != null) {
            System.out.println("Energía actual: " + jugador.getEnergia());
        }
    }

    public void agregarEntidad(EntidadVideojuego entidad) {
        if (entidad == null) return;
        entidades.add(entidad);
        System.out.println("Entidad añadida: " + entidad.getNombre() + " en posición (" + entidad.getX() + "," + entidad.getY() + ")");
    }

    public void eliminarEntidadesInactivas() {
        Iterator<EntidadVideojuego> it = entidades.iterator();
        while (it.hasNext()) {
            EntidadVideojuego e = it.next();
            if (!e.isActiva()) {
                System.out.println(e.getNombre() + " eliminado de la pista");
                it.remove();
            }
        }
    }

    public void comprobarColisiones() {
        if (jugador == null) return;
        for (EntidadVideojuego e : new ArrayList<>(entidades)) {
            if (e == jugador) continue;
            if (!e.isActiva()) continue;

            if (jugador.colisionaCon(e)) {
                System.out.println("Colisión detectada: " + jugador.getNombre() + " con " + e.getNombre());
                String tipo = e.getTipo();
                switch (tipo) {
                    case TIPO_PREMIO:
                        sistemaPuntuacion.sumarPuntos(50);
                        e.desactivar();
                        System.out.println(jugador.getNombre() + " suma 50 puntos");
                        break;
                    case TIPO_BONUS:
                        sistemaPuntuacion.sumarPuntos(25);
                        e.desactivar();
                        System.out.println(jugador.getNombre() + " suma 25 puntos (BONUS)");
                        break;
                    case TIPO_OBSTACULO:
                        jugador.recibirDanio(20);
                        e.desactivar(); // evitar daño infinito
                        System.out.println(jugador.getNombre() + " pierde 20 puntos de energía");
                        if (jugador.getEnergia() <= 0) {
                            estado = ESTADO_GAME_OVER;
                            System.out.println("Energía a 0. Estado cambiado a GAME_OVER");
                        }
                        break;
                    default:
                        System.out.println("Colisión con tipo desconocido: " + tipo);
                }
            }
        }
    }

    // Simula un guardado rápido devolviendo un JSON-like String
    public String generarGuardadoRapido() {
        String jugadorNombre = (jugador != null) ? jugador.getNombre() : "N/A";
        int x = (jugador != null) ? jugador.getX() : -1;
        int y = (jugador != null) ? jugador.getY() : -1;
        int energia = (jugador != null) ? jugador.getEnergia() : 0;
        int puntuacion = sistemaPuntuacion.getPuntuacion();

        String json = String.format("{\"estado\":\"%s\",\"puntuacion\":%d,\"jugador\":\"%s\",\"x\":%d,\"y\":%d,\"energia\":%d}",
                estado, puntuacion, jugadorNombre, x, y, energia);
        return json;
    }

    // getters
    public EntidadVideojuego getJugador() { return jugador; }
    public SistemaPuntuacion getSistemaPuntuacion() { return sistemaPuntuacion; }
    public String getEstado() { return estado; }
}