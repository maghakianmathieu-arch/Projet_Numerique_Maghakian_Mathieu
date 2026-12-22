package projet_culture_numerique;

import java.util.HashSet;

public class Partie {
    private final String mot;
    private final HashSet<Character> lettres = new HashSet<>();

    public Partie(String mot) {
        this.mot = mot.toUpperCase();
    }

    public String motCache() {
        String resultat = "";
        for (char c : mot.toCharArray()) {
            resultat += (lettres.contains(c) ? c : '_') + " ";
        }
        return resultat;
    }
}
