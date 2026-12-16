package ahorcado;

public class Jugador {
    private final String nombre;
    private int partidasGanadas = 0;

    public Jugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

    public String getNombre() {
        return nombre;
    }
    public int getPartidasGanadas() {
        return partidasGanadas;
    }
    public void incrementarPartidasGanadas() {
        partidasGanadas++;
    }
}
