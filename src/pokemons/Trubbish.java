package pokemons;

import pokemons.moves.*;
import ru.ifmo.se.pokemon.*;

public class Trubbish extends Pokemon {
    public Trubbish(String name, int level) {
        super(name, level);
        setType(Type.POISON);
        setStats(50,50,62,40,62,65);
        setMove(new Facade(), new AcidSpray(), new Confide());
    }
}
