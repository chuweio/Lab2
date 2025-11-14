package pokemons;

import pokemons.moves.*;
import ru.ifmo.se.pokemon.*;

public class Lombre extends Pokemon {
    public Lombre(String name, int level) {
        super(name, level);
        setType(Type.WATER, Type.GRASS);
        setStats(60,50,50,60,70,50);
        setMove(new EnergyBall(), new SwordsDance(), new ZenHeadbutt());
    }
}
