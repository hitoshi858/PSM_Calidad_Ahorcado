package ahorcado;

/**
 * Competición entre dos jugadores al mejor de cinco partidas.
 * En cada partida un jugador propone la palabra y el otro la adivina,
 * y los papeles se cambian al acabar cada partida.
 * Gana la competición el primero que llega a tres victorias.
 */
public class Competicion {

    public static final int MAX_PARTIDAS = 5;
    public static final int VICTORIAS_PARA_GANAR = 3;

    private final Jugador[] jugadores;
    private int partidasJugadas = 0;
    private int indiceProponente = 0;

    public Competicion(Jugador j1, Jugador j2) {
        if (j1 == null || j2 == null) {
            throw new IllegalArgumentException("Hacen falta dos jugadores");
        }
        this.jugadores = new Jugador[] {j1, j2};
    }

    public Jugador getProponente() {
        return jugadores[indiceProponente];
    }

    public Jugador getAdivinador() {
        return jugadores[1 - indiceProponente];
    }

    /**
     * Apunta el resultado de una partida. Si el adivinador acierta la palabra
     * gana él; si no, la victoria es para el proponente.
     */
    public void registrarResultado(boolean adivinadorAcierta) {
        if (haTerminado()) {
            throw new IllegalStateException("La competición ya ha terminado");
        }
        if (adivinadorAcierta) {
            getAdivinador().incrementarPartidasGanadas();
        } else {
            getProponente().incrementarPartidasGanadas();
        }
        partidasJugadas++;
    }

    /**
     * Cambia los papeles: el que proponía pasa a adivinar y al revés.
     */
    public void alternarRoles() {
        indiceProponente = 1 - indiceProponente;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    /**
     * Marcador actual. Ejemplo: "Ana 2 - 1 Luis"
     */
    public String getMarcador() {
        return jugadores[0].getNombre() + " " + jugadores[0].getPartidasGanadas()
                + " - " + jugadores[1].getPartidasGanadas() + " " + jugadores[1].getNombre();
    }

    public boolean haTerminado() {
        return partidasJugadas >= MAX_PARTIDAS
                || jugadores[0].getPartidasGanadas() >= VICTORIAS_PARA_GANAR
                || jugadores[1].getPartidasGanadas() >= VICTORIAS_PARA_GANAR;
    }

    /**
     * Devuelve el jugador con más victorias, o null si la competición
     * todavía no ha terminado.
     */
    public Jugador getGanador() {
        if (!haTerminado()) {
            return null;
        }
        return jugadores[0].getPartidasGanadas() > jugadores[1].getPartidasGanadas()
                ? jugadores[0] : jugadores[1];
    }
}
