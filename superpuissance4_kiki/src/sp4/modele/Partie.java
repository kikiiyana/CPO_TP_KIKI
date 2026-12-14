package sp4.modele;
/**
 *
 * @author iyanarekiki
 */
public class Partie {

    private final Joueur[] joueurs;
    private final PlateauDeJeu plateau;
    private Joueur joueurCourant;

    public Partie(Joueur joueur1, Joueur joueur2) {
        this.joueurs = new Joueur[]{joueur1, joueur2};
        this.plateau = new PlateauDeJeu();
        this.plateau.placerTrousNoirsAleatoires(4);
        this.plateau.placerDesintegrateursAleatoires(4);
        this.joueurCourant = joueur1;
    }

    public PlateauDeJeu getPlateau() {
        return plateau;
    }

    public Joueur getJoueurCourant() {
        return joueurCourant;
    }

    public void changerJoueurCourant() {
        if (joueurCourant == joueurs[0]) {
            joueurCourant = joueurs[1];
        } else {
            joueurCourant = joueurs[0];
        }
    }

    public boolean jouerJeton(int colonne) {
        if (joueurCourant == null || plateau.trouverLigneDisponible(colonne) == -1) {
            return false;
        }
        Jeton jeton = joueurCourant.retirerJeton();
        if (jeton == null) {
            return false;
        }
        boolean pose = plateau.ajouterJetonDansColonne(jeton, colonne);
        if (!pose) {
            joueurCourant.ajouterJeton(jeton);
            return false;
        }

        int lignePosee = plateau.trouverLigneDisponible(colonne) - 1;
        if (lignePosee >= 0) {
            if (plateau.ramasserDesintegrateur(lignePosee, colonne)) {
                joueurCourant.ajouterDesintegrateur();
            }
            CelluleDeGrille cellule = plateau.getCellule(lignePosee, colonne);
            if (cellule != null && cellule.aTrouNoir()) {
                cellule.activerTrouNoir();
            }
        }

        if (!aUnVainqueur()) {
            changerJoueurCourant();
        }
        return true;
    }

    public boolean utiliserDesintegrateur(int ligne, int colonne) {
        if (joueurCourant == null || joueurCourant.getNombreDesintegrateurs() <= 0) {
            return false;
        }
        CelluleDeGrille cellule = plateau.getCellule(ligne, colonne);
        if (cellule == null || !cellule.estOccupee()) {
            return false;
        }
        Jeton cible = cellule.getJeton();
        if (cible == null || joueurCourant.getCouleur().equalsIgnoreCase(cible.getCouleur())) {
            return false;
        }

        if (!joueurCourant.utiliserDesintegrateur()) {
            return false;
        }
        plateau.supprimerJetonAvecGravite(ligne, colonne);

        if (!aUnVainqueur()) {
            changerJoueurCourant();
        }
        return true;
    }

    public boolean aUnVainqueur() {
        return getVainqueur() != null;
    }

    public Joueur getVainqueur() {
        for (Joueur j : joueurs) {
            if (j != null && plateau.aQuatreJetonsAlignes(j.getCouleur())) {
                return j;
            }
        }
        return null;
    }
}