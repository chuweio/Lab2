package pokemons.moves;

import ru.ifmo.se.pokemon.*;
public class EnergyBall extends SpecialMove {
    public EnergyBall() {
        super(Type.GRASS, 90, 100);
    }

    protected void applyOppDamage(Pokemon p, double v) {
        p.setMod(Stat.HP, (int) Math.round(v));
    }

    protected void applyOppEffects(Pokemon p) {
        if (Math.random() <= 0.1) {
            p.setMod(Stat.SPECIAL_DEFENSE, -1);
        }
    }

    protected String describe() {
        return "Применил Energy Ball";
    }
}
