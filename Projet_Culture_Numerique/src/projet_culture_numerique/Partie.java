package projet_culture_numerique;

import java.util.HashSet;
import java.util.Scanner;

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

    public boolean estTrouve() {
        for (char c : mot.toCharArray()) {
            if (!lettres.contains(c)) {
                return false;
            }
        }
        return true;
    }

    // Renvoie true si le joueur gagne
    public boolean jouer(Scanner sc) {
        while (!estTrouve()) {
            System.out.println(motCache());
            System.out.print("Lettre : ");
            String saisie = sc.nextLine().trim().toUpperCase();
            if (saisie.length() != 1 || !Character.isLetter(saisie.charAt(0))) {
                System.out.println("Entrez une seule lettre.");
                continue;
            }
            char c = saisie.charAt(0);
            lettres.add(c);
        }
        System.out.println("Trouve : " + mot);
        return estTrouve();
    }
}
