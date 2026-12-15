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
        System.out.println("Palabra (" + partida.getPalabra().length() + " letras)");

        while (!partida.palabraCompleta()) 
        {
            System.out.println();
            System.out.println("Palabra: " + partida.getPalabraOculta());
            System.out.print("Introduce una letra: ");
            if (!entrada.hasNextLine()) {
                return;
            }
            String linea = entrada.nextLine().trim();

            if (linea.length() != 1 || !Character.isLetter(linea.charAt(0))) {
                System.out.println("Entrada no válida: introduce una sola letra.");
                continue;
            }

            if (partida.intentarLetra(linea.charAt(0))) {
                System.out.println("¡Bien! La letra está en la palabra.");
            } 
            else 
            {
                System.out.println("La letra no está en la palabra.");
                partida.fallos++;
                System.out.println(DibujoAhorcado.dibujar(partida.fallos));
            }
        
        
            if (partida.fallos >= 6) 
            {
                System.out.println("Has perdido. La palabra era: " + partida.getPalabra());
                return;
            }
        
        }

        System.out.println();
        System.out.println("Palabra: " + partida.getPalabraOculta());
    }
}
