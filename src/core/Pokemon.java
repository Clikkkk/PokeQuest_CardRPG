package core;

import cards.Card;
import cards.EnergyCard;
import cards.TrainerCard;
import java.util.ArrayList;
import java.util.List;

public abstract class Pokemon {
    protected String nombre;
    private int nivel;
    private int hp;
    private int hpMax;
    protected int energiaActual;

    // Fase 4: Cartas (Items)
    protected List<Card> mano = new ArrayList<>();

    public Pokemon(String nombre, int hpMax, int nivel) {
        this.nombre = nombre;
        this.hpMax = hpMax;
        this.hp = hpMax;
        this.nivel = nivel;
        this.energiaActual = 0;
    }

    // --- MODIFICACIÓN FASE 5: Coste de Energía y Template Method ---

    // Método público final: Define el "esqueleto" del ataque
    public void atacar(Pokemon objetivo) {
        if (this.energiaActual >= 1) {
            this.energiaActual -= 1; // Gasto de energía
            System.out.println(this.nombre + " gasta 1 energía (Restante: " + this.energiaActual + ")");
            this.ataqueElemental(objetivo); // Delegación a la subclase
        } else {
            System.out.println(this.nombre + " no tiene suficiente energía para atacar!");
            System.out.println("    (Intenta usar Forzarjeo - Daño minimo)");
            objetivo.recibirAtaque(5);
        }
    }

    // Método abstracto protegido: Los hijos definen SU forma de atacar
    protected abstract void ataqueElemental(Pokemon objetivo);

    public void recibirAtaque(int dano) {
        this.hp -= dano;
        if (this.hp < 0)
            this.hp = 0;

        System.out.println(this.nombre + " recibe " + dano + " de daño. HP: " + this.hp + "/" + this.hpMax);
        if (this.hp == 0)
            System.out.println(this.nombre + " se ha debilitado.");
    }

    public void mostrarMano() {
        System.out.print("Manos de " + this.nombre + ": [");
        for (Card c : mano) {
            System.out.print(c.getNombre() + ", ");
        }
        System.out.println("]");
    }

    // Fase 4: Gestión de Cartas
    public void robarCarta(Card carta) {
        mano.add(carta);
        // System.out.println(this.nombre + " obtiene carta: " + carta.getNombre());
    }

    public void usarCarta(int indice) {
        if (indice >= 0 && indice < mano.size()) {
            Card c = mano.get(indice);
            c.usar(this);
            mano.remove(indice); // Se gasta la carta
        }
    }

    // IA simple para usar cartas
    public void usarMejorCarta() {
        if (mano.isEmpty())
            return;

        // Estrategia simple: Si tengo poca vida, busco poción. Si no, uso energía.
        for (int i = 0; i < mano.size(); i++) {
            Card c = mano.get(i);
            if (this.hp < this.hpMax * 0.5 && c instanceof TrainerCard) {
                usarCarta(i);
                return;
            }
            if (c instanceof EnergyCard) {
                usarCarta(i);
                return;
            }
        }
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        if (hp < 0)
            this.hp = 0;
        else if (hp > this.hpMax)
            this.hp = this.hpMax;
        else
            this.hp = hp;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int n) {
        if (n > this.nivel)
            this.nivel = n;
    }

    public int getEnergiaActual() {
        return energiaActual;
    }

    public void ganarEnergia(int c) {
        this.energiaActual += c;
    }
}
