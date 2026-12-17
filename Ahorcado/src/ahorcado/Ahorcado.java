package ahorcado;

/**
 * Punto de entrada del juego del ahorcado en consola
 * (corresponde a la clase Main del diagrama de clases).
 *
 * @author angel
 */
public class Ahorcado {

    public static void main(String[] args) {
        EntradaConsola entrada = new EntradaConsola(System.in);

        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println("1. Jugar contra el sistema");
        System.out.println("2. Competición entre dos jugadores (al mejor de "
                + Competicion.MAX_PARTIDAS + ")");

        if (entrada.leerOpcion() == 2) {
            jugarCompeticion(entrada);
        } else {
            jugarContraSistema(entrada);
        }
    }

    /** Modo de la versión 1.0: el sistema elige la palabra. */
    private static void jugarContraSistema(EntradaConsola entrada) {
        Partida partida = new Partida(new SelectorPalabras().seleccionar());
        boolean ganada = jugarPartida(partida, entrada);

        System.out.println();
        if (ganada) {
            System.out.println("¡Enhorabuena! Has acertado la palabra: " + partida.getPalabra());
        } else {
            System.out.println("Has perdido. La palabra era: " + partida.getPalabra());
        }
    }

    /** Modo competición: dos jugadores al mejor de cinco, cambiando los papeles. */
    private static void jugarCompeticion(EntradaConsola entrada) {
        Jugador j1 = new Jugador(entrada.leerNombre("Nombre del jugador 1: "));
        Jugador j2 = new Jugador(entrada.leerNombre("Nombre del jugador 2: "));
        Competicion competicion = new Competicion(j1, j2);

        while (!competicion.haTerminado()) {
            Jugador proponente = competicion.getProponente();
            Jugador adivinador = competicion.getAdivinador();

            System.out.println();
            System.out.println("--- Partida " + (competicion.getPartidasJugadas() + 1)
                    + " de " + Competicion.MAX_PARTIDAS + " ---");
            System.out.println("Propone " + proponente.getNombre()
                    + " y adivina " + adivinador.getNombre() + ".");
            String palabra = entrada.leerPalabraSecreta(proponente.getNombre());
            entrada.limpiarPantalla();

            System.out.println(adivinador.getNombre() + ", te toca adivinar.");
            Partida partida = new Partida(palabra);
            boolean acierta = jugarPartida(partida, entrada);

            System.out.println();
            if (acierta) {
                System.out.println(adivinador.getNombre() + " acierta la palabra: " + partida.getPalabra());
            } else {
                System.out.println(adivinador.getNombre() + " no la acierta. La palabra era: "
                        + partida.getPalabra());
            }
            competicion.registrarResultado(acierta);
            competicion.alternarRoles();
            System.out.println("Marcador: " + competicion.getMarcador());
        }

        System.out.println();
        System.out.println("¡" + competicion.getGanador().getNombre() + " gana la competición! ("
                + competicion.getMarcador() + ")");
    }

    /**
     * Bucle de una partida, común a los dos modos.
     *
     * @return true si se acierta la palabra
     */
    private static boolean jugarPartida(Partida partida, EntradaConsola entrada) {
        System.out.println("Palabra de " + partida.getPalabra().length() + " letras. "
                + "Tienes " + Partida.MAX_FALLOS + " fallos.");

        while (!partida.haTerminado()) {
            System.out.println();
            System.out.println("Palabra: " + partida.getPalabraOculta());
            if (!partida.getLetrasIntentadas().isEmpty()) {
                System.out.println("Letras usadas: " + partida.getLetrasIntentadas());
            }

            switch (partida.intentarLetra(entrada.leerLetra())) {
                case REPETIDA -> System.out.println("Ya habías dicho esa letra, no cuenta como intento.");
                case ACIERTO -> System.out.println("¡Bien! La letra está en la palabra.");
                case FALLO -> {
                    System.out.println("La letra no está en la palabra.");
                    System.out.println(DibujoAhorcado.dibujar(partida.getFallos()));
                }
            }
        }
        return partida.haGanado();
    }
}
