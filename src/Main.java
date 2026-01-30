import core.*;
import cards.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- POKEMON RPG CON CARTAS ---");

        List<Pokemon> mesa = new ArrayList<>();

        // Crear Pokemon
        Pokemon charizard = new PokemonFuego("Charizard", 10);
        Pokemon blastoise = new PokemonAgua("Blastoise", 10);
        Pokemon venusaur = new PokemonPlanta("Venusaur", 10);

        // Fase 4: Repartir Cartas
        charizard.robarCarta(new EnergyCard("Fuego"));
        charizard.robarCarta(new TrainerCard("Poción Máxima", "Pocion"));

        blastoise.robarCarta(new EnergyCard("Agua"));

        venusaur.robarCarta(new TrainerCard("Ataque X", "AtaqueX"));

        mesa.add(charizard);
        mesa.add(blastoise);
        mesa.add(venusaur);

        Random random = new Random();

        // Bucle de Batalla
        for (int ronda = 1; ronda <= 3; ronda++) {
            System.out.println("\n--- RONDA " + ronda + " ---");

            for (Pokemon atacante : mesa) {
                if (atacante.getHp() <= 0)
                    continue;

                // 1. Mostrar Mano y Energía
                atacante.mostrarMano();

                // 2. Fase de Cartas
                atacante.usarMejorCarta();

                // 2. Fase de Ataque
                Pokemon objetivo = null;
                do {
                    objetivo = mesa.get(random.nextInt(mesa.size()));
                } while (objetivo == atacante || objetivo.getHp() <= 0);

                atacante.atacar(objetivo);
                System.out.println("-------------------------");
            }
        }
    }
}
