/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;

/**
 *
 * @author iyanarekiki
 */
public class PlateauDeJeu {public static final int NB_LIGNES = 6;
    public static final int NB_COLONNES = 7;

    private final CelluleDeGrille[][] grille;

    public PlateauDeJeu() {
        this.grille = new CelluleDeGrille[NB_LIGNES][NB_COLONNES];
        for (int ligne = 0; ligne < NB_LIGNES; ligne++) {
            for (int colonne = 0; colonne < NB_COLONNES; colonne++) {
                this.grille[ligne][colonne] = new CelluleDeGrille();
            }
        }
    }

    public boolean estDansPlateau(int ligne, int colonne) {
        return ligne >= 0 && ligne < NB_LIGNES && colonne >= 0 && colonne < NB_COLONNES;
    }

    public CelluleDeGrille getCellule(int ligne, int colonne) {
        if (!estDansPlateau(ligne, colonne)) {
            return null;
        }
        return grille[ligne][colonne];
    }

    public int trouverLigneDisponible(int colonne) {
        if (colonne < 0 || colonne >= NB_COLONNES) {
            return -1;
        }
        for (int ligne = 0; ligne < NB_LIGNES; ligne++) {
            if (!grille[ligne][colonne].estOccupee()) {
                return ligne;
            }
        }
        return -1;
    }

    public boolean ajouterJetonDansColonne(Jeton jeton, int colonne) {
        if (jeton == null) {
            return false;
        }
        int ligneLibre = trouverLigneDisponible(colonne);
        if (ligneLibre == -1) {
            return false;
        }
        return grille[ligneLibre][colonne].placerJeton(jeton);
    }
    
}
