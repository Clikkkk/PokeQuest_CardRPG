package core;

public class PokemonPlanta extends Pokemon {
    public PokemonPlanta(String nombre, int nivel) {
        super(nombre, 100, nivel);
    }

    @Override
    protected void ataqueElemental(Pokemon objetivo) {
        int dano = 20;
        if (objetivo instanceof PokemonAgua) {
            System.out.println(
                    this.nombre + " [PLANTA] usa látigo cepa contra " + objetivo.getNombre() + " (Supereficaz)");
            dano *= 2;
        } else {
            System.out.println(this.nombre + " [PLANTA] ataca a " + objetivo.getNombre());
        }
        this.setHp(this.getHp() + 5); // Curación
        System.out.println(this.nombre + " recupera 5 HP.");
        objetivo.recibirAtaque(dano + (this.getNivel()));
    }
}
