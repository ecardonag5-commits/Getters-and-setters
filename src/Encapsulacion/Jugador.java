package Encapsulacion;

public class Jugador {
    private String nombre;
    private int puntajeActual;
    private int puntajeMaximo;

    public void setPuntajeActual(int puntaje) {
        if (puntaje >= 0)
            this.puntajeActual = puntaje;
    }

    public void actualizarPuntaje(int nuevoPuntaje) {
        if (nuevoPuntaje >= 0) {
            puntajeActual = nuevoPuntaje;
            if (nuevoPuntaje > puntajeMaximo) {
                puntajeMaximo = nuevoPuntaje;
            }
        }
    }
}
