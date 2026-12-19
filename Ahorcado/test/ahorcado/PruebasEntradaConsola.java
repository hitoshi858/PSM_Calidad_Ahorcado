package ahorcado;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Pruebas de la lectura de teclado. Se simula lo que escribe el usuario
 * y se oculta lo que el programa escribe en pantalla.
 * (La palabra secreta se prueba en PruebasJuegoCompleto, porque usa la consola real.)
 */
final class PruebasEntradaConsola {

    private PruebasEntradaConsola() {
    }

    static void ejecutar() {
        Comprobar.seccion("EntradaConsola");

        Comprobar.que("La opción 1 se lee bien", conSalidaOculta(() -> entrada("1\n").leerOpcion()) == 1);
        Comprobar.que("Una opción no válida se vuelve a pedir hasta que es 1 o 2",
                conSalidaOculta(() -> entrada("3\nhola\n\n 2 \n").leerOpcion()) == 2);

        Comprobar.que("Un nombre vacío se vuelve a pedir",
                conSalidaOculta(() -> entrada("\n   \n Ana \n").leerNombre("Nombre: ")).equals("Ana"));

        Comprobar.que("Se lee una letra", conSalidaOculta(() -> entrada("a\n").leerLetra()) == 'a');
        Comprobar.que("Se rechazan números, símbolos, varias letras y líneas vacías",
                conSalidaOculta(() -> entrada("5\n?\nab\n\nñ\n").leerLetra()) == 'ñ');

        ByteArrayOutputStream pantalla = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(pantalla, true, StandardCharsets.UTF_8));
        try {
            new EntradaConsola(System.in).limpiarPantalla();
        } finally {
            System.setOut(original);
        }
        long saltos = pantalla.toString(StandardCharsets.UTF_8).chars().filter(c -> c == '\n').count();
        Comprobar.que("Limpiar la pantalla deja al menos 40 líneas en blanco", saltos >= 40);
    }

    private static EntradaConsola entrada(String texto) {
        return new EntradaConsola(new ByteArrayInputStream(texto.getBytes(StandardCharsets.UTF_8)));
    }

    private static <T> T conSalidaOculta(java.util.function.Supplier<T> codigo) {
        PrintStream original = System.out;
        System.setOut(new PrintStream(new ByteArrayOutputStream(), true, StandardCharsets.UTF_8));
        try {
            return codigo.get();
        } finally {
            System.setOut(original);
        }
    }
}
