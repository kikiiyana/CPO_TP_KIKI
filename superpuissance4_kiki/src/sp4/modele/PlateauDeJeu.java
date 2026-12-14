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
    public boolean aQuatreJetonsAlignes(String couleur) {
        if (couleur == null) {
            return false;
        }
        int[][] directions = {
            {0, 1},
            {1, 0},
            {1, 1},
            {-1, 1}
        };

        for (int ligne = 0; ligne < NB_LIGNES; ligne++) {
            for (int colonne = 0; colonne < NB_COLONNES; colonne++) {
                for (int[] dir : directions) {
                    int compte = 0;
                    for (int pas = 0; pas < 4; pas++) {
                        int l = ligne + pas * dir[0];
                        int c = colonne + pas * dir[1];
                        if (!estDansPlateau(l, c)) {
                            break;
                        }
                        Jeton jeton = grille[l][c].getJeton();
                        if (jeton != null && couleur.equalsIgnoreCase(jeton.getCouleur())) {
                            compte++;
                        } else {
                            break;
                        }
                    }
                    if (compte == 4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public void placerTrousNoirsAleatoires(int nombre) {
        int places = 0;
        int securite = 0;
        while (places < nombre && securite < 500) {
            int l = (int) (Math.random() * NB_LIGNES);
            int c = (int) (Math.random() * NB_COLONNES);
            CelluleDeGrille cellule = grille[l][c];
            if (!cellule.aTrouNoir() && !cellule.estOccupee()) {
                cellule.placerTrouNoir();
                places++;
            }
            securite++;
        }
    }
    public boolean supprimerJetonAvecGravite(int ligne, int colonne) {
        if (!estDansPlateau(ligne, colonne) || !grille[ligne][colonne].estOccupee()) {
            return false;
        }
        for (int l = ligne; l < NB_LIGNES - 1; l++) {
            Jeton jetonDuDessus = grille[l + 1][colonne].getJeton();
            grille[l][colonne].supprimerJeton();
            if (jetonDuDessus != null) {
                grille[l][colonne].placerJeton(jetonDuDessus);
            }
        }
        grille[NB_LIGNES - 1][colonne].supprimerJeton();
        return true;
    }
    private final boolean[][] desintegrateurs = new boolean[NB_LIGNES][NB_COLONNES];

    public boolean aDesintegrateur(int ligne, int colonne) {
        return estDansPlateau(ligne, colonne) && desintegrateurs[ligne][colonne];
    }

    public boolean ramasserDesintegrateur(int ligne, int colonne) {
        if (!aDesintegrateur(ligne, colonne)) {
            return false;
        }
        desintegrateurs[ligne][colonne] = false;
        return true;
    }

    public void placerDesintegrateursAleatoires(int nombre) {
        int places = 0;
        int securite = 0;
        while (places < nombre && securite < 500) {
            int l = (int) (Math.random() * NB_LIGNES);
            int c = (int) (Math.random() * NB_COLONNES);
            CelluleDeGrille cellule = grille[l][c];
            if (!cellule.aTrouNoir() && !cellule.estOccupee() && !desintegrateurs[l][c]) {
                desintegrateurs[l][c] = true;
                places++;
            }
            securite++;
        }
    }
    }