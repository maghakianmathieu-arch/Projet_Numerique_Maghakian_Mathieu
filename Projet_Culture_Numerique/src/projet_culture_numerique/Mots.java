package projet_culture_numerique;

import java.util.Random;

public class Mots {
    private static final String[] LISTE = {
        "ordinateur", "clavier", "programme", "variable", "boucle",
        "fonction", "montagne", "voiture", "chocolat", "bibliotheque"
    };

    public static String auHasard() {
        return LISTE[new Random().nextInt(LISTE.length)];
    }
}
