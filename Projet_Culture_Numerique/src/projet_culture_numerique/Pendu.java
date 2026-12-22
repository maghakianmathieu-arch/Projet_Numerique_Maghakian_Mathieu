package projet_culture_numerique;

import java.util.Scanner;

public class Pendu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int victoires = 0;
        int parties = 0;
        String reponse;

        do {
            if (new Partie(Mots.auHasard()).jouer(sc)) {
                victoires++;
            }
            parties++;
            System.out.println("Score : " + victoires + " / " + parties);
            System.out.print("Rejouer ? (o/n) : ");
            reponse = sc.nextLine().trim();
        } while (reponse.equalsIgnoreCase("o"));
    }
}
