package ahorcado;

import java.util.List;
import java.util.Random;

/**
 * Selecciona al azar una palabra de un conjunto predefinido.
 */
public class SelectorPalabras {

    private static final List<String> PALABRAS = List.of(
            "CALIDAD", "SOFTWARE", "MEDICION", "PROCESO", "DEFECTO",
            "ESTIMACION", "PROYECTO", "INCREMENTO", "JAVA", "AHORCADO");

    private final Random random;

    public SelectorPalabras() {
        this(new Random());
    }

    public SelectorPalabras(Random random) {
        this.random = random;
    }

    public String seleccionar() {
        return PALABRAS.get(random.nextInt(PALABRAS.size()));
    }
}
