/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;

/**
 *
 * @author iyanarekiki
 */
public class CelluleDeGrille {
    private Jeton jetonCourant;
    private boolean trouNoir;
    private boolean desintegrateur;

    public CelluleDeGrille() {
        this.jetonCourant = null;
        this.trouNoir = false;
        this.desintegrateur = false;
    }

    public Jeton getJeton() {
        return jetonCourant;
    }

    public boolean estOccupee() {
        return jetonCourant != null;
    }

    public boolean placerJeton(Jeton jeton) {
        if (jeton == null || estOccupee()) {
            return false;
        }
        this.jetonCourant = jeton;
        return true;
    }

    public boolean aTrouNoir() {
        return trouNoir;
    }

    public void placerTrouNoir() {
        this.trouNoir = true;
    }

    public boolean aDesintegrateur() {
        return desintegrateur;
    }

    public void placerDesintegrateur() {
        this.desintegrateur = true;
    }
    public void supprimerJeton() {
        this.jetonCourant = null;
    }

    public boolean activerTrouNoir() {
        if (!trouNoir) {
            return false;
        }
        this.trouNoir = false;
        this.jetonCourant = null;
        return true;
    }
}
