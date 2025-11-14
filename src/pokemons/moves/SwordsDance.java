package pokemons.moves;

import ru.ifmo.se.pokemon.*;

public final class SwordsDance extends StatusMove{
    public SwordsDance() {
        super(Type.NORMAL, 0, 0);
    }

    protected void applySelfEffects(Pokemon p) {
        p.setMod(Stat.ATTACK,2);
    }

    protected String describe() {
        return "использует Swords Dance";
    }
}
