package ahorcado;

import java.io.Console;
import java.io.InputStream;
import java.util.Scanner;

/**
 * Lectura del teclado: opción del menú, nombres, letras y la palabra secreta.
 */
public class EntradaConsola {

    private static final int LINEAS_EN_BLANCO = 50;

    private final Scanner scanner;

    public EntradaConsola(InputStream in) {
        this.scanner = new Scanner(in);
    }

    /** Lee una línea; si se cierra la entrada termina el programa. */
    private String leerLinea() {
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("Entrada terminada. Hasta luego.");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    /** Devuelve 1 o 2 según la opción elegida en el menú. */
    public int leerOpcion() {
        while (true) {
            System.out.print("Elige una opción (1 o 2): ");
            String linea = leerLinea();
            if (linea.equals("1") || linea.equals("2")) {
                return Integer.parseInt(linea);
            }
            System.out.println("Opción no válida.");
        }
    }

    /** Lee un nombre que no esté vacío. */
    public String leerNombre(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String nombre = leerLinea();
            if (!nombre.isEmpty()) {
                return nombre;
            }
            System.out.println("El nombre no puede estar vacío.");
        }
    }

    /** Lee una sola letra. */
    public char leerLetra() {
        while (true) {
            System.out.print("Introduce una letra: ");
            String linea = leerLinea();
            if (linea.length() == 1 && Character.isLetter(linea.charAt(0))) {
                return linea.charAt(0);
            }
            System.out.println("Entrada no válida: introduce una sola letra.");
        }
    }

    /**
     * Lee la palabra que propone un jugador sin que el rival la vea.
     * Si hay consola, la palabra no se muestra al escribirla; si no
     * (por ejemplo, en la salida de NetBeans), se limpia la pantalla después.
     */
    public String leerPalabraSecreta(String jugador) {
        Console consola = System.console();
        while (true) {
            String mensaje = jugador + ", escribe la palabra (el rival no debe mirar): ";
            String palabra;
            if (consola != null) {
                char[] leida = consola.readPassword(mensaje);
                if (leida == null) {
                    System.exit(0);
                }
                palabra = new String(leida).trim();
            } else {
                System.out.print(mensaje);
                palabra = leerLinea();
            }
            if (!palabra.isEmpty() && palabra.chars().allMatch(Character::isLetter)) {
                return palabra;
            }
            System.out.println("La palabra solo puede tener letras.");
        }
    }

    /** Deja la pantalla en blanco para que no se vea lo escrito antes. */
    public void limpiarPantalla() {
        for (int i = 0; i < LINEAS_EN_BLANCO; i++) {
            System.out.println();
        }
    }
}
