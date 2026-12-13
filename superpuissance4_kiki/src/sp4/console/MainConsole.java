/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.console;
import sp4.modele.Jeton;
import sp4.modele.Joueur;
import sp4.modele.PlateauDeJeu;
/**
 *
 * @author iyanarekiki
 */
public class MainConsole {
    public static void main(String[] args) {
        PlateauDeJeu plateau = new PlateauDeJeu();
        Joueur j1 = new Joueur("Joueur 1", "rouge");
        Joueur j2 = new Joueur("Joueur 2", "jaune");

        plateau.ajouterJetonDansColonne(j1.retirerJeton(), 3);
        plateau.ajouterJetonDansColonne(j2.retirerJeton(), 3);
        plateau.ajouterJetonDansColonne(j1.retirerJeton(), 3);
        plateau.ajouterJetonDansColonne(j2.retirerJeton(), 4);

        afficherPlateau(plateau);
        System.out.println("Jetons restants " + j1.getNom() + " : " + j1.getNombreJetonsRestants());
        System.out.println("Jetons restants " + j2.getNom() + " : " + j2.getNombreJetonsRestants());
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
