package com.f1alonso;

import java.util.Objects;

// ...existing code...
public class EntidadVideojuego {
    // Atributos privados
    private String nombre;
    private String tipo;
    private int x;
    private int y;
    private int w;
    private int h;
    private int energia;
    private String imagen;
    private boolean activa;

    // Constructor completo
    public EntidadVideojuego(String nombre, String tipo, int x, int y, int w, int h, int energia, String imagen, boolean activa) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.energia = energia;
        this.imagen = imagen;
        this.activa = activa;
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public int getW() { return w; }
    public void setW(int w) { this.w = w; }

    public int getH() { return h; }
    public void setH(int h) { this.h = h; }

    public int getEnergia() { return energia; }
    public void setEnergia(int energia) { this.energia = energia; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    // Mover la entidad en el espacio (dx, dy)
    public void mover(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    // Recibir daño (resta energía, sin bajar de 0)
    public void recibirDanio(int cantidad) {
        this.energia = Math.max(0, this.energia - cantidad);
    }

    // Desactivar la entidad (por ejemplo al recoger premio o tras colisión)
    public void desactivar() {
        this.activa = false;
    }

    // Comprobar colisión con otra entidad (colisión AABB)
    public boolean colisionaCon(EntidadVideojuego otraEntidad) {
        if (otraEntidad == null) return false;
        return this.x < otraEntidad.getX() + otraEntidad.getW()
            && this.x + this.w > otraEntidad.getX()
            && this.y < otraEntidad.getY() + otraEntidad.getH()
            && this.y + this.h > otraEntidad.getY();
    }

    @Override
    public String toString() {
        return nombre + " (" + tipo + ") en (" + x + "," + y + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EntidadVideojuego)) return false;
        EntidadVideojuego that = (EntidadVideojuego) o;
        return x == that.x && y == that.y && w == that.w && h == that.h && Objects.equals(nombre, that.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, x, y, w, h);
    }
}