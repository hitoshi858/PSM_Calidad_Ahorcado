package ahorcado;

/** Pruebas de la letra repetida en Partida (issue #8, v1.1). */
final class PruebasPartida {

    private PruebasPartida() {
    }

    static void ejecutar() {
        Comprobar.seccion("Letra repetida (#8)");

        Partida p = new Partida("java");
        Comprobar.que("La primera vez una letra que está devuelve ACIERTO",
                p.intentarLetra('a') == ResultadoIntento.ACIERTO);
        Comprobar.que("Repetir una letra acertada devuelve REPETIDA y no suma fallo",
                p.intentarLetra('a') == ResultadoIntento.REPETIDA && p.getFallos() == 0);
        Comprobar.que("La primera vez una letra que no está devuelve FALLO",
                p.intentarLetra('x') == ResultadoIntento.FALLO && p.getFallos() == 1);
        Comprobar.que("Repetirla en mayúscula también es REPETIDA y no suma otro fallo",
                p.intentarLetra('X') == ResultadoIntento.REPETIDA && p.getFallos() == 1);
        Comprobar.que("Repetir una acertada en otra caja es REPETIDA",
                p.intentarLetra('A') == ResultadoIntento.REPETIDA);
        p.intentarLetra('j');
        Comprobar.que("Las letras usadas salen en orden y sin repetir",
                p.getLetrasIntentadas().equals("A, X, J"));

        Partida nueva = new Partida("sol");
        Comprobar.que("Una partida nueva no tiene letras usadas", nueva.getLetrasIntentadas().isEmpty());

        Partida repetidas = new Partida("sol");
        for (int i = 0; i < 10; i++) {
            repetidas.intentarLetra('z');
        }
        Comprobar.que("Repetir 10 veces la misma letra fallada no hace perder",
                repetidas.getFallos() == 1 && !repetidas.haTerminado());

        Partida limite = new Partida("sol");
        for (char c : "abcde".toCharArray()) {
            limite.intentarLetra(c);
        }
        for (char c : "abcde".toCharArray()) {
            limite.intentarLetra(c);
        }
        Comprobar.que("Con 5 fallos, repetir esas letras no lleva al sexto fallo",
                limite.getFallos() == 5 && !limite.haPerdido());
        limite.intentarLetra('s');
        limite.intentarLetra('o');
        limite.intentarLetra('l');
        Comprobar.que("Y se puede ganar todavía", limite.haGanado());
    }
}
