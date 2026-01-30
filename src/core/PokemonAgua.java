package core;

public class PokemonAgua extends Pokemon {
    public PokemonAgua(String nombre, int nivel) {
        super(nombre, 120, nivel);
    }

    @Override
    protected void ataqueElemental(Pokemon objetivo) {
        int dano = 15;
        if (objetivo instanceof PokemonFuego) {
            System.out.println(this.nombre + " [AGUA] lanza chorro a " + objetivo.getNombre() + " (Supereficaz)");
            dano *= 2;
        } else {
            System.out.println(this.nombre + " [AGUA] ataca a " + objetivo.getNombre());
        }
        objetivo.recibirAtaque(dano + (this.getNivel()));
    }
}
