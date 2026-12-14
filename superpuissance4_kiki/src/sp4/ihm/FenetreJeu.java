package sp4.ihm;
/**
 *
 * @author iyanarekiki
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import sp4.modele.Jeton;
import sp4.modele.Joueur;
import sp4.modele.Partie;
import sp4.modele.PlateauDeJeu;

public class FenetreJeu extends JFrame {

    private final String nomJoueur1;
    private final String couleurJoueur1;
    private final String nomJoueur2;
    private final String couleurJoueur2;

    private Partie partie;
    private final JLabel labelTour;
    private final JButton boutonDesintegrateur;
    private final JButton boutonNouvellePartie;
    private final JButton[][] boutonsGrille;
    private boolean modeDesintegrateurActif;

    public FenetreJeu(Joueur joueur1, Joueur joueur2) {
        this.nomJoueur1 = joueur1.getNom();
        this.couleurJoueur1 = joueur1.getCouleur();
        this.nomJoueur2 = joueur2.getNom();
        this.couleurJoueur2 = joueur2.getCouleur();

        this.partie = new Partie(
                new Joueur(nomJoueur1, couleurJoueur1),
                new Joueur(nomJoueur2, couleurJoueur2)
        );
        this.boutonsGrille = new JButton[PlateauDeJeu.NB_LIGNES][PlateauDeJeu.NB_COLONNES];
        this.modeDesintegrateurActif = false;

        setTitle("Super Puissance 4");
        setSize(580, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel bandeauHaut = new JPanel(new BorderLayout(4, 4));
        labelTour = new JLabel("", SwingConstants.CENTER);
        bandeauHaut.add(labelTour, BorderLayout.CENTER);

        JPanel panneauActions = new JPanel(new FlowLayout(FlowLayout.CENTER));
        boutonDesintegrateur = new JButton("Utiliser un désintégrateur");
        boutonDesintegrateur.addActionListener(e -> basculerModeDesintegrateur());
        panneauActions.add(boutonDesintegrateur);

        boutonNouvellePartie = new JButton("Nouvelle partie");
        boutonNouvellePartie.addActionListener(e -> demarrerNouvellePartie());
        panneauActions.add(boutonNouvellePartie);

        bandeauHaut.add(panneauActions, BorderLayout.SOUTH);

        add(bandeauHaut, BorderLayout.NORTH);

        JPanel panneauGrille = new JPanel(
                new GridLayout(PlateauDeJeu.NB_LIGNES, PlateauDeJeu.NB_COLONNES, 4, 4)
        );
        panneauGrille.setBackground(Color.DARK_GRAY);

        for (int ligne = PlateauDeJeu.NB_LIGNES - 1; ligne >= 0; ligne--) {
            for (int colonne = 0; colonne < PlateauDeJeu.NB_COLONNES; colonne++) {
                JButton bouton = new JButton();
                bouton.setOpaque(true);
                bouton.setBorderPainted(false);
                final int lCliquee = ligne;
                final int cCliquee = colonne;
                bouton.addActionListener(e -> gererClicCase(lCliquee, cCliquee));
                boutonsGrille[ligne][colonne] = bouton;
                panneauGrille.add(bouton);
            }
        }

        add(panneauGrille, BorderLayout.CENTER);
        mettreAJourAffichage();
    }

    private void demarrerNouvellePartie() {
        Joueur j1 = new Joueur(nomJoueur1, couleurJoueur1);
        Joueur j2 = new Joueur(nomJoueur2, couleurJoueur2);
        this.partie = new Partie(j1, j2);
        this.modeDesintegrateurActif = false;

        for (int ligne = 0; ligne < PlateauDeJeu.NB_LIGNES; ligne++) {
            for (int colonne = 0; colonne < PlateauDeJeu.NB_COLONNES; colonne++) {
                boutonsGrille[ligne][colonne].setEnabled(true);
            }
        }
        mettreAJourAffichage();
    }

    private void basculerModeDesintegrateur() {
        if (partie.aUnVainqueur()) {
            return;
        }
        Joueur courant = partie.getJoueurCourant();
        if (!modeDesintegrateurActif && courant.getNombreDesintegrateurs() <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Tu n'as aucun désintégrateur disponible.",
                    "Désintégrateur indisponible",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        modeDesintegrateurActif = !modeDesintegrateurActif;
        mettreAJourAffichage();
    }

    private void gererClicCase(int ligne, int colonne) {
        if (partie.aUnVainqueur()) {
            return;
        }

        Joueur joueurQuiJoue = partie.getJoueurCourant();
        boolean actionValide;

        if (modeDesintegrateurActif) {
            actionValide = partie.utiliserDesintegrateur(ligne, colonne);
            if (!actionValide) {
                JOptionPane.showMessageDialog(
                        this,
                        "Choisis une case contenant un jeton adverse.",
                        "Cible invalide",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            modeDesintegrateurActif = false;
        } else {
            actionValide = partie.jouerJeton(colonne);
            if (!actionValide) {
                JOptionPane.showMessageDialog(
                        this,
                        "Coup impossible dans cette colonne.",
                        "Coup invalide",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
        }

        mettreAJourAffichage();

        if (partie.aUnVainqueur()) {
            desactiverGrille();
            JOptionPane.showMessageDialog(
                    this,
                    "Bravo " + joueurQuiJoue.getNom() + " ! Tu as gagné !",
                    "Fin de partie",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void mettreAJourAffichage() {
        PlateauDeJeu plateau = partie.getPlateau();
        for (int ligne = 0; ligne < PlateauDeJeu.NB_LIGNES; ligne++) {
            for (int colonne = 0; colonne < PlateauDeJeu.NB_COLONNES; colonne++) {
                Jeton jeton = plateau.getCellule(ligne, colonne).getJeton();
                JButton bouton = boutonsGrille[ligne][colonne];
                if (jeton == null) {
                    bouton.setBackground(Color.WHITE);
                } else if ("rouge".equalsIgnoreCase(jeton.getCouleur())) {
                    bouton.setBackground(Color.RED);
                } else {
                    bouton.setBackground(Color.YELLOW);
                }
            }
        }

        if (partie.aUnVainqueur()) {
            labelTour.setText("Victoire de " + partie.getVainqueur().getNom() + " !");
            boutonDesintegrateur.setEnabled(false);
        } else {
            Joueur courant = partie.getJoueurCourant();
            String texte = "Tour de " + courant.getNom() + " (" + courant.getCouleur() + ")"
                    + " | Jetons : " + courant.getNombreJetonsRestants()
                    + " | Désintégrateurs : " + courant.getNombreDesintegrateurs();
            if (modeDesintegrateurActif) {
                texte += " [MODE DÉSINTÉGRATEUR : clique sur un jeton adverse]";
            }
            labelTour.setText(texte);
            boutonDesintegrateur.setEnabled(courant.getNombreDesintegrateurs() > 0);
        }
    }

    private void desactiverGrille() {
        for (int ligne = 0; ligne < PlateauDeJeu.NB_LIGNES; ligne++) {
            for (int colonne = 0; colonne < PlateauDeJeu.NB_COLONNES; colonne++) {
                boutonsGrille[ligne][colonne].setEnabled(false);
            }
        }
    }
}