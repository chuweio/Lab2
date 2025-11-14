package pokemons.moves;

import ru.ifmo.se.pokemon.*;

public class CalmMind extends PhysicalMove
{
    public CalmMind() {
        super(Type.PSYCHIC,0,0);
    }

    protected void applySelfDamage(Pokemon p) {
        p.setMod(Stat.SPECIAL_ATTACK, 1);
        p.setMod(Stat.SPECIAL_DEFENSE,1);
    }

    protected String describe() {
        return "использует Calm Mind";
    }
}
