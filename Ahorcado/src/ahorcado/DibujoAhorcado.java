package ahorcado;

/**
 * Dibujo en ASCII del ahorcado según el número de fallos (0 a 6).
 * Cada fallo añade una parte: cabeza, cuerpo, brazos y piernas.
 */
public final class DibujoAhorcado {

    private DibujoAhorcado() {
    }

    public static String dibujar(int fallos) {
        if (fallos < 0 || fallos > Partida.MAX_FALLOS) {
            throw new IllegalArgumentException("Número de fallos fuera de rango: " + fallos);
        }

        String cabeza = fallos >= 1 ? " O " : "   ";

        String tronco = switch (fallos) {
            case 0, 1 -> "   ";
            case 2    -> " | ";
            case 3    -> "/| ";
            default   -> "/|\\";
        };

        String piernas = switch (fallos) {
            case 0, 1, 2, 3, 4 -> "   ";
            case 5             -> "/  ";
            default            -> "/ \\";
        };

        return "  +---+\n"
             + "  |   |\n"
             + " " + cabeza + "  |\n"
             + " " + tronco + "  |\n"
             + " " + piernas + "  |\n"
             + "=========";
    }
}
