# 🐉 PokeQuest - RPG de Cartas en Java

Este proyecto implementa un simulador de batallas Pokémon aplicando los 4 pilares de la Programación Orientada a Objetos (POO): **Herencia, Encapsulamiento, Polimorfismo y Abstracción**.

Además, incluye un sistema de **Cartas (Items)** para potenciar la estrategia.

---

## 🚀 Cómo Ejecutar el Proyecto

Para compilar y ejecutar el proyecto desde la terminal (estando en la carpeta raíz `pokemon`):

```bash
# 1. Compilar todo el código fuente
javac src/core/*.java src/cards/*.java src/Main.java

# 2. Ejecutar la simulación
java -cp src Main
```

---

## 📚 Características Implementadas

### 1. Herencia y Abstracción (La Jerarquía)
La clase base es `Pokemon` (Abstracta), que define lo que *es* una entidad.
- **`PokemonFuego`**: Hace daño x2 a Planta.
- **`PokemonAgua`**: Hace daño x2 a Fuego.
- **`PokemonPlanta`**: Se cura a sí mismo al atacar (Drenadoras).

### 2. Encapsulamiento ("Anti-Hack")
Todos los atributos críticos están protegidos.
- **HP Seguro**: `setHp(int)` impide tener vida negativa.
- **Nivel Seguro**: `setNivel(int)` impide bajar de nivel (levelear hacia atrás).

### 3. Polimorfismo (La Batalla)
El bucle principal (`Main.java`) no sabe qué tipos de Pokémon hay en la mesa, solo sabe que son objetos `Pokemon`.
- Al llamar a `p.atacar(objetivo)`, Java decide automáticamente qué versión ejecutar (fuego, agua o planta) en tiempo de ejecución.

### 4. Sistema de Cartas (Fase 4)
Cada Pokémon tiene una "Mano" de cartas (`List<Card>`) que puede usar antes de atacar.
- **`EnergyCard`**: Acumula energía.
- **`TrainerCard`**: Efectos especiales como `Poción` (curar HP) o `Ataque X`.

---

## 📂 Estructura del Proyecto

El código está organizado en **paquetes** para mantener el orden:

```text
src/
├── core/           # Lógica principal de las Entidades
│   ├── Pokemon.java        (Clase Padre Abstracta)
│   ├── PokemonFuego.java   (Hijo)
│   ├── PokemonAgua.java    (Hijo)
│   └── PokemonPlanta.java  (Hijo)
│
├── cards/          # Sistema de Cartas (Items)
│   ├── Card.java           (Clase Base)
│   ├── TrainerCard.java    (Pociones, Buffs)
│   └── EnergyCard.java     (Energía)
│
└── Main.java       # Simulación del Juego (Punto de entrada)
```

---

## 🛑 Posibles Errores Comunes

- **"No se encuentra o no se pudo cargar la clase principal Main"**:
    - Asegúrate de estar en la carpeta raíz `pokemon/` y no dentro de `src/`.
    - Ejecuta con `java -cp src Main`.
