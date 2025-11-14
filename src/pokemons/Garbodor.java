package pokemons;

import pokemons.moves.*;
import ru.ifmo.se.pokemon.*;

public class Garbodor extends Pokemon {
    public Garbodor(String name, int level) {
        super(name, level);
        setType(Type.POISON);
        setStats(80,95,82,60,82,75);
        setMove(new Facade(), new AcidSpray(), new Confide(), new Thunderbolt());
    }
}
