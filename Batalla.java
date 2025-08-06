import java.util.ArrayList;
import java.util.List;


public class Batalla {
    private Entrenador entrenador1;
    private Entrenador entrenador2;
    private int rondasGanadas1;
    private int rondasGanadas2;
    private boolean batallaEjecutada;
    private List<String> resumenRondas;

    public Batalla(Entrenador e1, Entrenador e2) {
        this.entrenador1 = e1;
        this.entrenador2 = e2;
        this.rondasGanadas1 = 0;
        this.rondasGanadas2 = 0;
        this.batallaEjecutada = false;
        this.resumenRondas = new ArrayList<>();
    }

    public List<String> iniciarBatalla() {
        resumenRondas.clear();
        rondasGanadas1 = 0;
        rondasGanadas2 = 0;
        batallaEjecutada = true;

        resumenRondas.add("Inicia la batalla:");

        for (int ronda = 0; ronda < 4; ronda++) {
            resumenRondas.add("\n--- Ronda " + (ronda + 1) + " ---");

            Pokemon p1 = entrenador1.getPokemones().get(ronda % entrenador1.getPokemones().size());
            Pokemon p2 = entrenador2.getPokemones().get(ronda % entrenador2.getPokemones().size());

            resumenRondas.add(entrenador1.getNombre() + " usará a " + p1.getNombre());
            resumenRondas.add(entrenador2.getNombre() + " usará a " + p2.getNombre());

            int ataque1 = p1.getAtaque();
            int ataque2 = p2.getAtaque();

            if (p1.getHabilidad().tieneHabilidad()) {
                ataque1 += 15;
                resumenRondas.add(p1.getNombre() + " activó su habilidad: " + p1.getHabilidad().getNombre());
            }

            if (p2.getHabilidad().tieneHabilidad()) {
                ataque2 += 15;
                resumenRondas.add(p2.getNombre() + " activó su habilidad: " + p2.getHabilidad().getNombre());
            }

            resumenRondas.add("Ataque total de " + p1.getNombre() + ": " + ataque1);
            resumenRondas.add("Ataque total de " + p2.getNombre() + ": " + ataque2);

            if (ataque1 > ataque2) {
                resumenRondas.add("Gana la ronda: " + entrenador1.getNombre());
                rondasGanadas1++;
            } else if (ataque2 > ataque1) {
                resumenRondas.add("Gana la ronda: " + entrenador2.getNombre());
                rondasGanadas2++;
            } else {
                resumenRondas.add("La ronda termina en empate.");
            }
        }

        resumenRondas.add("\nFin de la batalla.");
        return resumenRondas;
    }

 public String decirGanador() {
        if (!batallaEjecutada) {
            return "Primero debe ejecutar la batalla (opción 1).";
        }

        if (rondasGanadas1 > rondasGanadas2) {
            return "Ganador final: " + entrenador1.getNombre();
        } else if (rondasGanadas2 > rondasGanadas1) {
            return "Ganador final: " + entrenador2.getNombre();
        } else {
            return "Empate";
        }
    }
}