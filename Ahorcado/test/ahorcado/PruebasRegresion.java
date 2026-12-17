package ahorcado;

import java.util.Random;

/**
 * Pruebas de regresión de la versión 1.1.
 * Comprueban que lo de la versión 1.0 sigue funcionando y prueban lo nuevo.
 * No necesitan JUnit: se ejecutan con
 *   java -cp out ahorcado.PruebasRegresion
 */
public class PruebasRegresion {

    private static int correctas = 0;
    private static int falladas = 0;

    public static void main(String[] args) {
        System.out.println("=== Pruebas de regresión (v1.0) ===");
        selectorDevuelvePalabraDeLaLista();
        palabraSeMuestraConGuiones();
        letraAcertadaEnTodasSusPosiciones();
        mayusculasYMinusculasCuentanIgual();
        seisFallosEsDerrota();
        acertarTodasLasLetrasEsVictoria();
        dibujoCambiaConCadaFallo();

        System.out.println();
        System.out.println("=== Pruebas de lo nuevo (v1.1) ===");
        letraRepetidaNoConsumeIntento();
        letraFalladaRepetidaNoSumaOtroFallo();
        competicionTerminaAlLlegarATres();
        competicionLlegaAQuintaSiVan2a2();
        rolesSeAlternan();
        victoriaParaProponenteSiAdivinadorFalla();

        System.out.println();
        System.out.println("Resultado: " + correctas + " correctas, " + falladas + " falladas");
        if (falladas > 0) {
            System.exit(1);
        }
    }

    // ---------- v1.0 ----------

    static void selectorDevuelvePalabraDeLaLista() {
        String palabra = new SelectorPalabras(new Random(1)).seleccionar();
        comprobar("El selector devuelve una palabra en mayúsculas",
                !palabra.isEmpty() && palabra.equals(palabra.toUpperCase()));
    }

    static void palabraSeMuestraConGuiones() {
        Partida p = new Partida("java");
        comprobar("La palabra empieza oculta con guiones", p.getPalabraOculta().equals("_ _ _ _"));
    }

    static void letraAcertadaEnTodasSusPosiciones() {
        Partida p = new Partida("java");
        p.intentarLetra('a');
        comprobar("La A aparece en todas sus posiciones", p.getPalabraOculta().equals("_ A _ A"));
    }

    static void mayusculasYMinusculasCuentanIgual() {
        Partida p = new Partida("Java");
        comprobar("La j minúscula acierta", p.intentarLetra('j') == ResultadoIntento.ACIERTO);
    }

    static void seisFallosEsDerrota() {
        Partida p = new Partida("sol");
        for (char c : "abcdef".toCharArray()) {
            p.intentarLetra(c);
        }
        comprobar("Con 6 fallos la partida está perdida",
                p.getFallos() == Partida.MAX_FALLOS && p.haPerdido() && p.haTerminado());
    }

    static void acertarTodasLasLetrasEsVictoria() {
        Partida p = new Partida("sol");
        p.intentarLetra('s');
        p.intentarLetra('o');
        p.intentarLetra('l');
        comprobar("Acertando todas las letras se gana", p.haGanado() && p.haTerminado());
    }

    static void dibujoCambiaConCadaFallo() {
        boolean distintos = true;
        for (int i = 1; i <= Partida.MAX_FALLOS; i++) {
            if (DibujoAhorcado.dibujar(i).equals(DibujoAhorcado.dibujar(i - 1))) {
                distintos = false;
            }
        }
        comprobar("Cada fallo añade una parte al dibujo", distintos);
    }

    // ---------- v1.1 ----------

    static void letraRepetidaNoConsumeIntento() {
        Partida p = new Partida("java");
        p.intentarLetra('a');
        comprobar("Repetir una letra acertada devuelve REPETIDA y no suma fallo",
                p.intentarLetra('a') == ResultadoIntento.REPETIDA && p.getFallos() == 0);
    }

    static void letraFalladaRepetidaNoSumaOtroFallo() {
        Partida p = new Partida("java");
        p.intentarLetra('x');
        p.intentarLetra('X');
        comprobar("Repetir una letra fallada solo cuenta un fallo", p.getFallos() == 1);
    }

    static void competicionTerminaAlLlegarATres() {
        Competicion c = new Competicion(new Jugador("Ana"), new Jugador("Luis"));
        // Luis adivina y acierta; después Ana adivina y falla (punto para Luis); y otra vez Luis acierta
        c.registrarResultado(true);
        c.alternarRoles();
        c.registrarResultado(false);
        c.alternarRoles();
        c.registrarResultado(true);
        comprobar("La competición acaba al llegar a 3 victorias sin jugar las 5",
                c.haTerminado() && c.getPartidasJugadas() == 3
                && c.getGanador().getNombre().equals("Luis"));
    }

    static void competicionLlegaAQuintaSiVan2a2() {
        Competicion c = new Competicion(new Jugador("Ana"), new Jugador("Luis"));
        for (int i = 0; i < 4; i++) {
            c.registrarResultado(true); // siempre gana el que adivina: se reparten 2-2
            c.alternarRoles();
        }
        boolean siguePendiente = !c.haTerminado();
        c.registrarResultado(true);
        comprobar("Con 2-2 se juega la quinta y después termina",
                siguePendiente && c.haTerminado() && c.getPartidasJugadas() == 5);
    }

    static void rolesSeAlternan() {
        Jugador ana = new Jugador("Ana");
        Jugador luis = new Jugador("Luis");
        Competicion c = new Competicion(ana, luis);
        boolean antes = c.getProponente() == ana && c.getAdivinador() == luis;
        c.alternarRoles();
        boolean despues = c.getProponente() == luis && c.getAdivinador() == ana;
        comprobar("Los papeles se cambian entre partidas", antes && despues);
    }

    static void victoriaParaProponenteSiAdivinadorFalla() {
        Jugador ana = new Jugador("Ana");
        Competicion c = new Competicion(ana, new Jugador("Luis"));
        c.registrarResultado(false);
        comprobar("Si el adivinador falla, el punto es del proponente",
                ana.getPartidasGanadas() == 1 && c.getMarcador().equals("Ana 1 - 0 Luis"));
    }

    private static void comprobar(String descripcion, boolean ok) {
        System.out.println((ok ? "[OK]    " : "[FALLA] ") + descripcion);
        if (ok) {
            correctas++;
        } else {
            falladas++;
        }
    }
}
