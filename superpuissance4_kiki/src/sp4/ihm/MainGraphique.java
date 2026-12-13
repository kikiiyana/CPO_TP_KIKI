/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.ihm;
import javax.swing.SwingUtilities;
import sp4.modele.Joueur;
/**
 *
 * @author iyanarekiki
 */
public class MainGraphique {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Joueur j1 = new Joueur("Joueur 1", "rouge");
            Joueur j2 = new Joueur("Joueur 2", "jaune");
            FenetreJeu fenetre = new FenetreJeu(j1, j2);
            fenetre.setVisible(true);
        });
    }
}
