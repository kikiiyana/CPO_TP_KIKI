/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
import sp4.modele.Jeton;
import sp4.modele.Joueur;
import sp4.modele.Partie;
import sp4.modele.PlateauDeJeu;
/**
 *
 * @author iyanarekiki
 */
public class MainConsole {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Joueur j1 = new Joueur("Joueur 1", "rouge");
        Joueur j2 = new Joueur("Joueur 2", "jaune");
        Partie partie = new Partie(j1, j2);

        while (!partie.aUnVainqueur()) {
            afficherPlateau(partie.getPlateau());
            Joueur joueurActif = partie.getJoueurCourant();
            System.out.println("Au tour de " + joueurActif.getNom() + " (" + joueurActif.getCouleur() + ") — Choisis une colonne (0 à 6) :");

            if (!scanner.hasNextInt()) {
                System.out.println("Merci d'entrer un nombre entre 0 et 6.");
                scanner.next();
                continue;
            }

            int colonne = scanner.nextInt();
            boolean coupValide = partie.jouerJeton(colonne);
            if (!coupValide) {
                System.out.println("Coup impossible (colonne invalide, pleine ou plus de jetons). Réessaie !");
            }
        }

        afficherPlateau(partie.getPlateau());
        System.out.println("Bravo " + partie.getVainqueur().getNom() + " ! Tu as aligné 4 jetons !");
        scanner.close();
    }

    private static void afficherPlateau(PlateauDeJeu plateau) {
        for (int ligne = PlateauDeJeu.NB_LIGNES - 1; ligne >= 0; ligne--) {
            System.out.print("|");
            for (int colonne = 0; colonne < PlateauDeJeu.NB_COLONNES; colonne++) {
                Jeton jeton = plateau.getCellule(ligne, colonne).getJeton();
                if (jeton == null) {
                    System.out.print(" . ");
                } else if ("rouge".equalsIgnoreCase(jeton.getCouleur())) {
                    System.out.print(" R ");
                } else {
                    System.out.print(" J ");
                }
                System.out.print("|");
            }
            System.out.println();
        }
        System.out.println("  0   1   2   3   4   5   6  ");
    }
    
}
