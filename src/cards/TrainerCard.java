package cards;

import core.Pokemon;

public class TrainerCard extends Card {
    private String efecto;

    public TrainerCard(String nombre, String efecto) {
        super(nombre);
        this.efecto = efecto;
    }

    @Override
    public void usar(Pokemon usuario) {
        System.out.println("(!) " + usuario.getNombre() + " usa carta de Entrenador: " + this.nombre);

        if (efecto.equalsIgnoreCase("Pocion")) {
            usuario.setHp(usuario.getHp() + 50);
            System.out.println("    + Curación aplicada.");
        } else if (efecto.equalsIgnoreCase("AtaqueX")) {
            System.out.println("    + Ataque aumentado (Simulado).");
        }
    }
}
