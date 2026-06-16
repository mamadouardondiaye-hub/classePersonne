package utils;

import java.util.Scanner;

public class Saisie {
    private static Scanner scanner = new Scanner(System.in);

    public static String lireTexte(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public static int lireEntier(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.println("Erreur : Veuillez saisir un nombre valide.");
            System.out.print(message);
            scanner.next();
        }
        int choix = scanner.nextInt();
        scanner.nextLine();
        return choix;
    }
}