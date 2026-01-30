package core;

public class PokemonFuego extends Pokemon {
    public PokemonFuego(String nombre, int nivel) {
        super(nombre, 80, nivel);
    }

    @Override
    protected void ataqueElemental(Pokemon objetivo) {
        int dano = 25;
        if (objetivo instanceof PokemonPlanta) {
            System.out.println(this.nombre + " [FUEGO] lanza llamarada a " + objetivo.getNombre() + " (Supereficaz)");
            dano *= 2;
        } else {
            System.out.println(this.nombre + " [FUEGO] ataca a " + objetivo.getNombre());
        }
        objetivo.recibirAtaque(dano + (this.getNivel()));
    }
}
