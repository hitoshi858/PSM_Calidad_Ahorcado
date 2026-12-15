package ahorcado;

/**
 * Dibujo en ASCII del ahorcado según el número de fallos (0 a 6).
 */
public final class DibujoAhorcado {

    private DibujoAhorcado() {
    }

    public static String dibujar(int fallos) {
        switch (fallos) {
            case 0:
                return "  +---+\n"
                     + "  |   |\n"
                     + "      |\n"
                     + "      |\n"
                     + "      |\n"
                     + "=========";
            case 1: // cabeza
                return "  +---+\n"
                     + "  |   |\n"
                     + "  O   |\n"
                     + "      |\n"
                     + "      |\n"
                     + "=========";
            case 2: // cuerpo
                return "  +---+\n"
                     + "  |   |\n"
                     + "  O   |\n"
                     + "  |   |\n"
                     + "      |\n"
                     + "=========";
            case 3: // brazo izquierdo
                return "  +---+\n"
                     + "  |   |\n"
                     + "  O   |\n"
                     + " /|   |\n"
                     + "      |\n"
                     + "=========";
            case 4: // brazo derecho
                return "  +---+\n"
                     + "  |   |\n"
                     + "  O   |\n"
                     + " /|\\  |\n"
                     + "      |\n"
                     + "=========";
            case 5: // pierna izquierda
                return "  +---+\n"
                     + "  |   |\n"
                     + "  O   |\n"
                     + " /|\\  |\n"
                     + " /    |\n"
                     + "=========";
            case 6: // pierna derecha
                return "  +---+\n"
                     + "  |   |\n"
                     + "  O   |\n"
                     + " /|\\  |\n"
                     + " / \\  |\n"
                     + "=========";
            default:
                throw new IllegalArgumentException("Número de fallos fuera de rango: " + fallos);
        }
    }
}
