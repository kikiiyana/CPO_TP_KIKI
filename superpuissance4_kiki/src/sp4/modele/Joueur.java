/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;
import java.util.ArrayList;
/**
 *
 * @author iyanarekiki
 */
public class Joueur {private final String nom;
    private final String couleur;
    private final ArrayList<Jeton> reserve;
    private int nombreDesintegrateurs;

    public Joueur(String nom, String couleur) {
        this.nom = nom;
        this.couleur = couleur;
        this.reserve = new ArrayList<>();
        this.nombreDesintegrateurs = 0;

        for (int i = 0; i < 24; i++) {
            this.reserve.add(new Jeton(couleur));
        }
    }

    public String getNom() {
        return nom;
    }

    public String getCouleur() {
        return couleur;
    }

    public int getNombreJetonsRestants() {
        return reserve.size();
    }

    public int getNombreDesintegrateurs() {
        return nombreDesintegrateurs;
    }

    public boolean ajouterJeton(Jeton jeton) {
        if (jeton == null) {
            return false;
        }
        return reserve.add(jeton);
    }

    public Jeton retirerJeton() {
        if (reserve.isEmpty()) {
            return null;
        }
        return reserve.remove(reserve.size() - 1);
    }

    public void obtenirDesintegrateur() {
        nombreDesintegrateurs++;
    }

    public boolean utiliserDesintegrateur() {
        if (nombreDesintegrateurs <= 0) {
            return false;
        }
        nombreDesintegrateurs--;
        return true;
    }
    
}
