package ahorcado;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

/**
 * Pruebas del programa entero (menú y competición, issues #6 y #7).
 * Arrancan el juego en otro proceso, le escriben lo que teclearía
 * el usuario y miran lo que sale por pantalla.
 */
final class PruebasJuegoCompleto {

    private PruebasJuegoCompleto() {
    }

    static void ejecutar() {
        Comprobar.seccion("Juego completo: menú y competición (#6 y #7)");

        // Ana propone "sol" y Luis la acierta (0-1). Cambian los papeles:
        // Luis propone "pan" y Ana falla 6 letras, punto para Luis (0-2).
        // Ana propone "luz" y Luis la acierta (0-3): gana Luis en la tercera.
        String competicion = String.join("\n",
                "3",            // opción no válida
                "2",
                "",             // nombre vacío
                "Ana", "Luis",
                "hola1",        // palabra con un número: se rechaza
                "sol",
                "s", "s", "o", "l",   // la segunda s está repetida
                "pan",
                "x", "y", "z", "w", "q", "k",
                "luz",
                "l", "u", "z") + "\n";
        String salida = jugar(competicion);

        Comprobar.que("El menú ofrece los dos modos",
                salida.contains("1. Jugar contra el sistema") && salida.contains("2. Competición"));
        Comprobar.que("Una opción no válida del menú se rechaza", salida.contains("Opción no válida"));
        Comprobar.que("Un nombre vacío se rechaza", salida.contains("El nombre no puede estar vacío"));
        Comprobar.que("Una palabra con números se rechaza", salida.contains("La palabra solo puede tener letras"));
        Comprobar.que("En la primera partida propone Ana y adivina Luis",
                salida.contains("Propone Ana y adivina Luis"));
        Comprobar.que("En la segunda partida se cambian los papeles",
                salida.contains("Propone Luis y adivina Ana"));
        Comprobar.que("La palabra propuesta no aparece en pantalla hasta que se adivina",
                !antesDe(salida, "Luis acierta la palabra: SOL").contains("SOL")
                && salida.contains("Palabra: _ _ _"));
        Comprobar.que("Se limpia la pantalla después de escribir la palabra",
                salida.contains("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n"));
        Comprobar.que("Repetir una letra avisa y no cuenta", salida.contains("Ya habías dicho esa letra"));
        Comprobar.que("Si el adivinador falla, el punto es del proponente",
                salida.contains("Ana no la acierta. La palabra era: PAN")
                && salida.contains("Marcador: Ana 0 - 2 Luis"));
        Comprobar.que("El marcador se muestra tras cada partida",
                salida.contains("Marcador: Ana 0 - 1 Luis") && salida.contains("Marcador: Ana 0 - 3 Luis"));
        Comprobar.que("La competición acaba al llegar a 3 victorias (no se juega la cuarta)",
                salida.contains("¡Luis gana la competición! (Ana 0 - 3 Luis)")
                && !salida.contains("Partida 4 de 5"));

        // Cinco partidas en las que siempre acierta el que adivina. Ana propone en la 1, 3 y 5,
        // así que tras cuatro partidas van 2-2 y la quinta la gana Luis, que adivina.
        String cinco = String.join("\n",
                "2", "Ana", "Luis",
                "sol", "s", "o", "l",
                "pan", "p", "a", "n",
                "luz", "l", "u", "z",
                "mar", "m", "a", "r",
                "rio", "r", "i", "o") + "\n";
        String salidaCinco = jugar(cinco);
        Comprobar.que("Con 2 - 2 se juega la quinta partida",
                salidaCinco.contains("Marcador: Ana 2 - 2 Luis") && salidaCinco.contains("Partida 5 de 5"));
        Comprobar.que("Tras la quinta hay ganador y termina",
                salidaCinco.contains("¡Luis gana la competición! (Ana 2 - 3 Luis)"));

        // El modo contra el sistema sigue funcionando con el menú nuevo
        String contraSistema = jugar("1\n" + "e\na\no\ni\nc\nr\nt\nd\nn\nm\np\ns\nl\nf\nw\nj\nv\nh\ny\n");
        Comprobar.que("La opción 1 juega contra el sistema y termina la partida",
                contraSistema.contains("Palabra de ")
                && (contraSistema.contains("¡Enhorabuena!") || contraSistema.contains("Has perdido")));

        String cortado = jugar("2\nAna\n");
        Comprobar.que("Si se corta la entrada a medias, el programa se despide sin errores",
                cortado.contains("Entrada terminada") && !cortado.contains("Exception"));
    }

    private static String antesDe(String texto, String marca) {
        int i = texto.indexOf(marca);
        return i < 0 ? texto : texto.substring(0, i);
    }

    /** Arranca el juego, le pasa la entrada y devuelve todo lo que escribe. */
    private static String jugar(String entrada) {
        String java = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
        ProcessBuilder pb = new ProcessBuilder(java, "-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8",
                "-cp", System.getProperty("java.class.path"), "ahorcado.Ahorcado");
        pb.redirectErrorStream(true);
        try {
            Process proceso = pb.start();
            try (OutputStream teclado = proceso.getOutputStream()) {
                teclado.write(entrada.getBytes(StandardCharsets.UTF_8));
            }
            ByteArrayOutputStream pantalla = new ByteArrayOutputStream();
            try (InputStream in = proceso.getInputStream()) {
                in.transferTo(pantalla);
            }
            if (!proceso.waitFor(20, TimeUnit.SECONDS)) {
                proceso.destroyForcibly();
                return "(el juego no terminó)";
            }
            // En Windows los saltos de línea son \r\n: se dejan como \n.
            return pantalla.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        } catch (Exception e) {
            return "(no se pudo arrancar el juego: " + e + ")";
        }
    }
}
