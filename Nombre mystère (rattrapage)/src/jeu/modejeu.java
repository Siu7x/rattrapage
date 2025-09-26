package jeu;

import java.util.Random;
import java.util.Scanner;

public class modejeu {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

//génère un code aléatoire
        int valeur = rand.nextInt(10000);
        String code = String.format("%04d", valeur);

//nombre maximum d'essais
        int essaisMax = 10;
        boolean trouve = false;

        System.out.println("Un code secret à 4 chiffres a été généré !");
        System.out.println("Vous avez " + essaisMax + " tentatives pour le deviner.");

        for (int essai = 1; essai <= essaisMax; essai++) {
            System.out.print("Essai " + essai + " → Entrez votre proposition : ");
            String proposition = scanner.nextLine();

//vérifie qui'l y a 4 chiffres
            if (!proposition.matches("\\d{4}")) {
                System.out.println("⚠️ Entrez un nombre à 4 chiffres !");
                essai--;
                continue;
            }

//partie gagnée
            if (proposition.equals(code)) {
                System.out.println("vous avez trouvé !");
                trouve = true;
                break;
            } else {
//indice
                int propositionInt = Integer.parseInt(proposition);
                int codeInt = Integer.parseInt(code);

                if (propositionInt < codeInt) {
                    System.out.println("Mauvaise réponse, le code est plus grand.");
                } else {					//je n'ai pas réussi à mettre l'indice en (-, = ou +)
                    System.out.println("Mauvaise réponse, le code est plus petit.");
                }

                int essaisRestants = essaisMax - essai;
                if (essaisRestants > 0) {
                    System.out.println("Il vous reste " + essaisRestants + " tentative(s).");
                }
            }
        }
//partie perdue
        if (!trouve) {
            System.out.println("Vous avez perdu.");
        }

        scanner.close();
    }
}
