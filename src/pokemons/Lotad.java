package pokemons;

import pokemons.moves.*;
import ru.ifmo.se.pokemon.*;

public class Lotad extends Pokemon {
    public Lotad(String name, int level) {
        super(name, level);
        setType(Type.WATER, Type.GRASS);
        setStats(40,30,30,40,50,30);
        setMove(new EnergyBall(), new SwordsDance());
    }
}
