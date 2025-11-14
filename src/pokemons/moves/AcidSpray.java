package pokemons.moves;

import ru.ifmo.se.pokemon.*;

public final class AcidSpray extends SpecialMove {
    public AcidSpray() {
        super(Type.POISON, 40, 100);
    }

    protected void applyOppEffects(Pokemon p) {
        p.setMod(Stat.SPECIAL_DEFENSE, -2);
    }

    protected String describe() {
        return "использует Acid Spray";
    }
}