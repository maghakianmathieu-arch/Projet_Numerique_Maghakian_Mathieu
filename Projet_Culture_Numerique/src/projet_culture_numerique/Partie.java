package projet_culture_numerique;

import java.util.HashSet;
import java.util.Scanner;

public class Partie {
    private final String mot;
    private final HashSet<Character> lettres = new HashSet<>();
    private int erreurs = 0;
    private static final int MAX = 6;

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
        while (!estTrouve() && erreurs < MAX) {
            dessiner();
            System.out.println(motCache());
            System.out.print("Lettre : ");
            String saisie = sc.nextLine().trim().toUpperCase();
            if (saisie.length() != 1 || !Character.isLetter(saisie.charAt(0))) {
                System.out.println("Entrez une seule lettre.");
                continue;
            }
            char c = saisie.charAt(0);
            if (!lettres.add(c)) {
                System.out.println("Lettre deja proposee.");
                continue;
            }
            if (mot.indexOf(c) < 0) {
                erreurs++;
                System.out.println("Rate ! Essais restants : " + (MAX - erreurs));
            }
        }
        dessiner();
        System.out.println((estTrouve() ? "Gagne ! " : "Perdu ! ") + "Le mot etait " + mot);
        return estTrouve();
    }

    private void dessiner() {
        System.out.println(" +---+");
        System.out.println(" |   " + (erreurs > 0 ? "O" : ""));
        System.out.println(" |  " + (erreurs > 2 ? "/" : " ") + (erreurs > 1 ? "|" : "") + (erreurs > 3 ? "\\" : ""));
        System.out.println(" |  " + (erreurs > 4 ? "/ " : "  ") + (erreurs > 5 ? "\\" : ""));
        System.out.println("===");
    }
}
