package jeu;

public class menu {

    public static void main(String[] args) {
        int choix;

        System.out.println("mode 1");
        System.out.println("mode 2");

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        choix = scanner.nextInt();

        if (choix == 1) {
            System.out.println("le jeu 1 se lance.");
            lancerJeu();
        } else if (choix == 2) {
            System.out.println("Mode de jeu non disponible.");
        }
        scanner.close();
    }
}
