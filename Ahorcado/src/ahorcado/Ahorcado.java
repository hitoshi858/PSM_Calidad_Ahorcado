package ahorcado;

/**
 * Punto de entrada del juego del ahorcado en consola
 * (corresponde a la clase Main del diagrama de clases).
 *
 * @author angel
 */
public class Ahorcado {

    public static void main(String[] args) {
        Partida partida = new Partida(new SelectorPalabras().seleccionar());

        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println("Palabra (" + partida.getPalabra().length() + " letras): "
                + partida.getPalabraOculta());
    }
}
