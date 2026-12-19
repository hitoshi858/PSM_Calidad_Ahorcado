package ahorcado;

/**
 * Utilidad mínima para las pruebas: cuenta las correctas y las falladas
 * y las muestra por pantalla. No necesita JUnit.
 */
final class Comprobar {

    private static int correctas = 0;
    private static int falladas = 0;

    private Comprobar() {
    }

    static void que(String descripcion, boolean ok) {
        System.out.println((ok ? "[OK]    " : "[FALLA] ") + descripcion);
        if (ok) {
            correctas++;
        } else {
            falladas++;
        }
    }

    /** Comprueba que el código lanza la excepción indicada. */
    static void lanza(String descripcion, Class<? extends Throwable> tipo, Runnable codigo) {
        boolean ok;
        try {
            codigo.run();
            ok = false;
        } catch (Throwable t) {
            ok = tipo.isInstance(t);
        }
        que(descripcion, ok);
    }

    static void seccion(String titulo) {
        System.out.println();
        System.out.println("=== " + titulo + " ===");
    }

    static int correctas() {
        return correctas;
    }

    static int falladas() {
        return falladas;
    }
}
