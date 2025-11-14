package pokemons.moves;

import ru.ifmo.se.pokemon.*;

public final class Rest extends StatusMove {
    public Rest() {
        super(Type.PSYCHIC, 0, 0);
    }

    protected void applySelfEffects(Pokemon p) {
        Effect sleep = new Effect().condition(Status.SLEEP).turns(2);
        p.setCondition(sleep);
        p.setMod(Stat.HP, (int)(p.getStat(Stat.HP) - p.getHP()));
    }

    protected String describe() {
        return "использует Rest и засыпает";
    }
}