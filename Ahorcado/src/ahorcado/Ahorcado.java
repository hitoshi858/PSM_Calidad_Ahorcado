package ahorcado;

import java.util.Scanner;

/**
 * Punto de entrada del juego del ahorcado en consola
 * (corresponde a la clase Main del diagrama de clases).
 *
 * @author angel
 */
public class Ahorcado {

    public static void main(String[] args) {
        Partida partida = new Partida(new SelectorPalabras().seleccionar());
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println("Palabra de " + partida.getPalabra().length() + " letras. "
                + "Tienes " + Partida.MAX_FALLOS + " fallos.");

        while (!partida.haTerminado()) {
            System.out.println();
            System.out.println("Palabra: " + partida.getPalabraOculta());
            if (!partida.getLetrasIntentadas().isEmpty()) {
                System.out.println("Letras usadas: " + partida.getLetrasIntentadas());
            }
            System.out.print("Introduce una letra: ");
            if (!entrada.hasNextLine()) {
                return;
            }
            String linea = entrada.nextLine().trim();

            if (linea.length() != 1 || !Character.isLetter(linea.charAt(0))) {
                System.out.println("Entrada no válida: introduce una sola letra.");
                continue;
            }

            switch (partida.intentarLetra(linea.charAt(0))) {
                case REPETIDA -> System.out.println("Ya habías dicho esa letra, no cuenta como intento.");
                case ACIERTO -> System.out.println("¡Bien! La letra está en la palabra.");
                case FALLO -> {
                    System.out.println("La letra no está en la palabra.");
                    System.out.println(DibujoAhorcado.dibujar(partida.getFallos()));
                }
            }
        }

        System.out.println();
        if (partida.haGanado()) {
            System.out.println("¡Enhorabuena! Has acertado la palabra: " + partida.getPalabra());
        } else {
            System.out.println("Has perdido. La palabra era: " + partida.getPalabra());
        }
    }
}
