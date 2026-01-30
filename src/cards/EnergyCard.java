package cards;

import core.Pokemon;

public class EnergyCard extends Card {
    private String tipo;

    public EnergyCard(String tipo) {
        super("Energía " + tipo);
        this.tipo = tipo;
    }

    @Override
    public void usar(Pokemon usuario) {
        System.out.println("(*) " + usuario.getNombre() + " equipa " + this.nombre);
        usuario.ganarEnergia(1);
    }
}
