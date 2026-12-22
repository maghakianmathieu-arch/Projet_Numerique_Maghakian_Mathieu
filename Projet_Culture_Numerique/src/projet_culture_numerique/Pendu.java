package projet_culture_numerique;

import java.util.Scanner;

public class Pendu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        new Partie(Mots.auHasard()).jouer(sc);
    }
}
