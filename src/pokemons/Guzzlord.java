package pokemons;

import pokemons.moves.*;
import ru.ifmo.se.pokemon.*;

public class Guzzlord extends Pokemon {
    public Guzzlord(String name, int level) {
        super(name, level);
        setType(Type.DARK, Type.DRAGON);
        setStats(223,101,53,97,53,43);
        setMove(new Confide(), new RazorLeaf(), new CalmMind(), new AirSlash());
    }
}
