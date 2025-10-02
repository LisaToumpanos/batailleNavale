package batailleNavale;
import java.awt.Color;
import javax.swing.*;


public class JoueurGraphique extends JoueurAvecGrille {
	private GrilleGraphique grilleTirs;

	public JoueurGraphique(GrilleNavaleGraphique grilleDefense, GrilleGraphique grilleTirs, String nom) {// permet
																											// d'obtenir
																											// un joueur
																											// graphique
																											// de nom
																											// nom qui
																											// effectue
																											// des tirs
																											// en
																											// cliquant
																											// sur
																											// grilleTirs
																											// et dont
																											// la flotte
																											// est
																											// placée
																											// sur
																											// grilleDefense
		super(grilleDefense, nom);
		this.grilleTirs = grilleTirs;
	}

	public JoueurGraphique(GrilleNavaleGraphique grilleDefense, GrilleGraphique grilleTirs) {// permet d'obtenir un
																								// joueur graphique qui
																								// effectue des tirs en
																								// cliquant sur
																								// grilleTirs et dont la
																								// flotte est placée sur
																								// grilleDefense.
		super(grilleDefense);
		this.grilleTirs = grilleTirs;
	}

	public Coordonnee choixAttaque() {// récupérer la coordonnée choisie depuis grilleTirs
		return this.grilleTirs.getCoordonneeSelectionnee();
	}

protected void retourDefense(Coordonnee c, int etat) {
		switch (etat) {
		case TOUCHE:
			JOptionPane.showMessageDialog(grilleTirs, "Vous avez été touché en " + c);
			break;
		case COULE:
			JOptionPane.showMessageDialog(grilleTirs, "Un navire a été coulé en " + c);
			break;
		case GAMEOVER:
			JOptionPane.showMessageDialog(grilleTirs, "Vous avez perdu...");
		}
	}

	protected void retourAttaque(Coordonnee c, int etat) {
		Color couleur = etat == A_L_EAU ? Color.BLUE : Color.RED;
		grilleTirs.colorie(c, couleur);
		switch (etat) {
		case TOUCHE:
			JOptionPane.showMessageDialog(grilleTirs, "Vous avez touché un navire en " + c);
			break;
		case COULE:
			JOptionPane.showMessageDialog(grilleTirs, "Vous avez coulé un navire en " + c);
			break;
		case GAMEOVER:
			JOptionPane.showMessageDialog(grilleTirs, "Vous avez gagné!!!");
		}
	}
}
