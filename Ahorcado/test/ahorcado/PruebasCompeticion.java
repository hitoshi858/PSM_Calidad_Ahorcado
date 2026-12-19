package ahorcado;

/** Pruebas de Jugador y Competicion (v1.1). */
final class PruebasCompeticion {

    private PruebasCompeticion() {
    }

    static void ejecutar() {
        Comprobar.seccion("Jugador");

        Jugador ana = new Jugador("  Ana ");
        Comprobar.que("El nombre se guarda sin espacios alrededor", ana.getNombre().equals("Ana"));
        Comprobar.que("Un jugador nuevo tiene 0 partidas ganadas", ana.getPartidasGanadas() == 0);
        ana.incrementarPartidasGanadas();
        ana.incrementarPartidasGanadas();
        Comprobar.que("Las victorias se van sumando", ana.getPartidasGanadas() == 2);
        Comprobar.lanza("No se puede crear un jugador sin nombre",
                IllegalArgumentException.class, () -> new Jugador(null));
        Comprobar.lanza("No se puede crear un jugador con el nombre en blanco",
                IllegalArgumentException.class, () -> new Jugador("  "));

        Comprobar.seccion("Competicion");

        Comprobar.lanza("Una competición necesita dos jugadores",
                IllegalArgumentException.class, () -> new Competicion(new Jugador("Ana"), null));

        Competicion nueva = nuevaCompeticion();
        Comprobar.que("Al empezar el marcador es 0 - 0 y no hay ganador",
                nueva.getMarcador().equals("Ana 0 - 0 Luis") && !nueva.haTerminado()
                && nueva.getGanador() == null && nueva.getPartidasJugadas() == 0);
        Comprobar.que("Al empezar propone el jugador 1 y adivina el 2",
                nueva.getProponente().getNombre().equals("Ana")
                && nueva.getAdivinador().getNombre().equals("Luis"));

        Competicion roles = nuevaCompeticion();
        roles.alternarRoles();
        boolean cambiados = roles.getProponente().getNombre().equals("Luis")
                && roles.getAdivinador().getNombre().equals("Ana");
        roles.alternarRoles();
        boolean vuelven = roles.getProponente().getNombre().equals("Ana");
        Comprobar.que("Los papeles se cambian y al cambiar dos veces vuelven a ser los de antes",
                cambiados && vuelven);

        Competicion acierto = nuevaCompeticion();
        acierto.registrarResultado(true);
        Comprobar.que("Si el adivinador acierta, el punto es suyo",
                acierto.getMarcador().equals("Ana 0 - 1 Luis") && acierto.getPartidasJugadas() == 1);

        Competicion fallo = nuevaCompeticion();
        fallo.registrarResultado(false);
        Comprobar.que("Si el adivinador falla, el punto es del proponente",
                fallo.getMarcador().equals("Ana 1 - 0 Luis"));

        Competicion tresCero = nuevaCompeticion();
        for (int i = 0; i < 3; i++) {
            tresCero.registrarResultado(true);
            tresCero.alternarRoles();
        }
        // Gana siempre el que adivina: Luis, Ana, Luis -> 1 - 2. Falta otra
        Comprobar.que("Con 1 - 2 la competición sigue", !tresCero.haTerminado()
                && tresCero.getMarcador().equals("Ana 1 - 2 Luis"));

        Competicion rapida = nuevaCompeticion();
        for (int i = 0; i < 3; i++) {
            rapida.registrarResultado(false); // siempre gana Ana, que siempre propone
        }
        Comprobar.que("Un 3 - 0 termina en la tercera partida",
                rapida.haTerminado() && rapida.getPartidasJugadas() == 3
                && rapida.getGanador().getNombre().equals("Ana"));
        Comprobar.lanza("No se pueden registrar partidas cuando ya ha terminado",
                IllegalStateException.class, () -> rapida.registrarResultado(true));

        Competicion tresUno = nuevaCompeticion();
        tresUno.registrarResultado(true);   // Luis adivina y acierta: 0-1
        tresUno.alternarRoles();
        tresUno.registrarResultado(true);   // Ana adivina y acierta: 1-1
        tresUno.alternarRoles();
        tresUno.registrarResultado(true);   // Luis acierta: 1-2
        tresUno.alternarRoles();
        tresUno.registrarResultado(false);  // Ana falla, punto para Luis: 1-3
        Comprobar.que("Un 3 - 1 termina en la cuarta partida sin jugar la quinta",
                tresUno.haTerminado() && tresUno.getPartidasJugadas() == 4
                && tresUno.getGanador().getNombre().equals("Luis")
                && tresUno.getMarcador().equals("Ana 1 - 3 Luis"));

        Competicion cinco = nuevaCompeticion();
        for (int i = 0; i < 4; i++) {
            cinco.registrarResultado(true);
            cinco.alternarRoles();
        }
        boolean pendiente = !cinco.haTerminado() && cinco.getGanador() == null
                && cinco.getMarcador().equals("Ana 2 - 2 Luis");
        cinco.registrarResultado(true); // Luis adivina y acierta la quinta
        Comprobar.que("Con 2 - 2 se juega la quinta y el ganador es quien llega a 3",
                pendiente && cinco.haTerminado() && cinco.getPartidasJugadas() == Competicion.MAX_PARTIDAS
                && cinco.getGanador().getNombre().equals("Luis"));
    }

    private static Competicion nuevaCompeticion() {
        return new Competicion(new Jugador("Ana"), new Jugador("Luis"));
    }
}
