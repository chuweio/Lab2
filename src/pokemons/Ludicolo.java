package pokemons;

import pokemons.moves.*;
import ru.ifmo.se.pokemon.*;

public class Ludicolo extends Pokemon {
    public Ludicolo(String name, int level) {
        super(name, level);
        setType(Type.WATER, Type.GRASS);
        setStats(80,70,70,90,100,70);
        setMove(new EnergyBall(), new SwordsDance(), new ZenHeadbutt(), new Rest());
    }
}
