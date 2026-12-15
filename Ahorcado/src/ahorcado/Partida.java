package ahorcado;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Estado de una partida del ahorcado.
 */
public class Partida {

    private final String palabra;
    int fallos = 0;
    private final Set<Character> letrasAcertadas = new LinkedHashSet<>();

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
     * Procesa una letra introducida por el jugador.
     *
     * @return true si la letra aparece en la palabra
     */
    public boolean intentarLetra(char letra) {
        if (!Character.isLetter(letra)) {
            throw new IllegalArgumentException("Debe introducir una letra");
        }
        char mayuscula = Character.toUpperCase(letra);
        if (palabra.indexOf(mayuscula) >= 0) {
            letrasAcertadas.add(mayuscula);
            return true;
        }
        return false;
    }

    /**
     * @return true cuando todas las letras de la palabra han sido acertadas
     */
    public boolean palabraCompleta() {
        for (int i = 0; i < palabra.length(); i++) {
            if (!letrasAcertadas.contains(palabra.charAt(i))) {
                return false;
            }
        }
        System.out.println("¡Enhorabuena! Has acertado la palabra: " + palabra);
        return true;
    }

    /**
     * Representa la palabra mostrando las letras acertadas en todas sus
     * posiciones y un guion en las demás, separados por espacios.
     * Ejemplo: "JAVA" tras acertar la A -> "_ A _ A"
     */
    public String getPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabra.length(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            char c = palabra.charAt(i);
            sb.append(letrasAcertadas.contains(c) ? c : '_');
        }
        return sb.toString();
    }
}
