package cards;

import core.Pokemon;

public abstract class Card {
    protected String nombre;

    public Card(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void usar(Pokemon usuario);
}
