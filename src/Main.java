import pokemons.*;
import ru.ifmo.se.pokemon.*;

 void main() {
    Battle b = new Battle();
    Pokemon fp1 = new Garbodor("Garbodor", 9); b.addAlly(fp1);
    Pokemon fp2 = new Lombre("Lombre", 27); b.addAlly(fp2);
    Pokemon fp3 = new Ludicolo("Ludicolo", 15); b.addAlly(fp3);

    Pokemon ep1 = new Guzzlord("Guzzlord", 11); b.addFoe(ep1);
    Pokemon ep2 = new Lotad("Lotad", 5); b.addFoe(ep2);
    Pokemon ep3 = new Trubbish("Trubbish", 32); b.addFoe(ep3);

    b.go();
}