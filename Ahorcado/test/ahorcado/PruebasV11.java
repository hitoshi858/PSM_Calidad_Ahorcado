package ahorcado;

/**
 * Todas las pruebas de la versión 1.1. No necesitan JUnit:
 *   javac -encoding UTF-8 -d out Ahorcado/src/ahorcado/*.java Ahorcado/test/ahorcado/*.java
 *   java -cp out ahorcado.PruebasV11
 */
public class PruebasV11 {

    public static void main(String[] args) {
        PruebasPartida.ejecutar();
        PruebasCompeticion.ejecutar();
        PruebasEntradaConsola.ejecutar();
        PruebasJuegoCompleto.ejecutar();

        System.out.println();
        System.out.println("Resultado: " + Comprobar.correctas() + " correctas, "
                + Comprobar.falladas() + " falladas");
        if (Comprobar.falladas() > 0) {
            System.exit(1);
        }
    }
}
