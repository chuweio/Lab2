package pokemons.moves;

import ru.ifmo.se.pokemon.*;

public class RazorLeaf extends PhysicalMove {

    public RazorLeaf() {
        super(Type.GRASS, 55, 95);
    }

    protected double calcCriticalHit(Pokemon att, Pokemon def) {
        if (Math.random() < 1.0 / 8) {
            return 2.0;
        }
        return 1.0;
    }

    protected String describe() {
        return "использует Razor Leaf";
    }
}
