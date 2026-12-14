package sp4.modele;
/**
 *
 * @author iyanarekiki
 */
import java.util.ArrayList;
import java.util.List;

public class Joueur {

    private final String nom;
    private final String couleur;
    private final List<Jeton> reserveJetons;
    private int nombreDesintegrateurs;

    public Joueur(String nom, String couleur) {
        this.nom = nom;
        this.couleur = couleur;
        this.reserveJetons = new ArrayList<>();
        this.nombreDesintegrateurs = 0;
        for (int i = 0; i < 21; i++) {
            this.reserveJetons.add(new Jeton(couleur));
        }
    }

    public String getNom() {
        return nom;
    }

    public String getCouleur() {
        return couleur;
    }

    public int getNombreJetonsRestants() {
        return reserveJetons.size();
    }

    public Jeton retirerJeton() {
        if (reserveJetons.isEmpty()) {
            return null;
        }
        return reserveJetons.remove(reserveJetons.size() - 1);
    }

    public void ajouterJeton(Jeton jeton) {
        if (jeton != null) {
            reserveJetons.add(jeton);
        }
    }

    public int getNombreDesintegrateurs() {
        return nombreDesintegrateurs;
    }

    public void ajouterDesintegrateur() {
        this.nombreDesintegrateurs++;
    }

    public boolean utiliserDesintegrateur() {
        if (nombreDesintegrateurs <= 0) {
            return false;
        }
        nombreDesintegrateurs--;
        return true;
    }
}