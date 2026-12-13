# Super Puissance 4 — Projet CPO (Java / NetBeans)

## Présentation du projet
Implémentation du jeu **Super Puissance 4** en Java sous Apache NetBeans dans le cadre du module de Conception et Programmation Objet (EPF).
Deux joueurs s'affrontent sur une grille de 6 lignes par 7 colonnes avec des règles enrichies : trous noirs absorbant les jetons, récupération de ses propres jetons avec tassement de la colonne, et désintégrateurs permettant de détruire un jeton adverse.

## Auteur
- **Nom :** Iyana Kiki
- **Identifiant GitHub :** à compléter

## Environnement technique
- **Langage :** Java (JDK 17+)
- **IDE :** Apache NetBeans (`Java with Ant`)
- **Gestion de versions :** Git / GitHub

## Architecture du projet
- `sp4.modele` : logique du jeu, plateau, cellules, jetons, joueurs et règles d'arbitrage.
- `sp4.console` : interface en ligne de commande (`MainConsole`).
- `sp4.ihm` : interface graphique Swing (`MainGraphique`, `FenetreJeu`, `CelluleGraphique`).

## Lancement du programme
1. Ouvrir le projet `superpuissance4_kiki` dans Apache NetBeans.
2. **Version console :** clic droit sur `sp4.console.MainConsole` > *Run File*.
3. **Version graphique :** clic droit sur `sp4.ihm.MainGraphique` > *Run File*.

## Suivi des jalons
- [ ] Jalon 1 : Objets du jeu, plateau et empilement
- [ ] Jalon 2 : Partie classique en console, tours et fin de partie
- [ ] Jalon 3 : Placement et activation des trous noirs
- [ ] Jalon 4 : Récupération de jetons et tassement
- [ ] Jalon 5 : Désintégrateurs visibles et cachés
- [ ] Jalon 6 : Interface graphique Swing
```[cite: 7, 21, 23, 24, 26, 31, 73]

Enregistre le fichier (`Cmd + S`), et dis-moi dès que c'est fait pour qu'on passe à l'initialisation Git et à ton premier fichier Java (`Jeton.java`) !
