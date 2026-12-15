package ahorcado;

/**
 * Estado de una partida del ahorcado.
 */
public class Partida {

    private final String palabra;

    public Partida(String palabra) {
        if (palabra == null || palabra.isBlank()) {
            throw new IllegalArgumentException("La palabra no puede estar vacía");
        }
        this.palabra = palabra.trim().toUpperCase();
    }

    public String getPalabra() {
        return palabra;
    }

    /**
     * Representa la palabra con un guion por cada letra, separados por espacios.
     * Ejemplo: "JAVA" -> "_ _ _ _"
     */
    public String getPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabra.length(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append('_');
        }
        return sb.toString();
    }
}
