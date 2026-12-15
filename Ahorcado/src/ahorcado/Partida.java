package ahorcado;

import java.util.HashSet;
import java.util.Set;

/**
 * Estado de una partida del ahorcado: la palabra, las letras acertadas
 * y el número de fallos.
 */
public class Partida {

    public static final int MAX_FALLOS = 6;

    private final String palabra;
    private final Set<Character> letrasAcertadas = new HashSet<>();
    private int fallos = 0;

    public Partida(String palabra) {
        if (palabra == null || palabra.isBlank()) {
            throw new IllegalArgumentException("La palabra no puede estar vacía");
        }
        this.palabra = palabra.trim().toUpperCase();
    }

    public String getPalabra() {
        return palabra;
    }

    public int getFallos() {
        return fallos;
    }

    /**
     * Procesa una letra: si está en la palabra la marca como acertada,
     * y si no, suma un fallo.
     *
     * @return true si la letra aparece en la palabra
     */
    public boolean intentarLetra(char letra) {
        char mayuscula = Character.toUpperCase(letra);
        if (palabra.indexOf(mayuscula) >= 0) {
            letrasAcertadas.add(mayuscula);
            return true;
        }
        fallos++;
        return false;
    }

    public boolean haGanado() {
        for (char c : palabra.toCharArray()) {
            if (!letrasAcertadas.contains(c)) {
                return false;
            }
        }
        return true;
    }

    public boolean haPerdido() {
        return fallos >= MAX_FALLOS;
    }

    public boolean haTerminado() {
        return haGanado() || haPerdido();
    }

    /**
     * Muestra las letras acertadas en su posición y un guion en las demás.
     * Ejemplo: "JAVA" tras acertar la A -> "_ A _ A"
     */
    public String getPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (char c : palabra.toCharArray()) {
            sb.append(letrasAcertadas.contains(c) ? c : '_').append(' ');
        }
        return sb.toString().trim();
    }
}
