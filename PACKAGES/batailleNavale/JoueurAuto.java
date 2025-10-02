package batailleNavale;

import java.util.Random;

public class JoueurAuto extends JoueurAvecGrille {

	public JoueurAuto(GrilleNavale g, String nom) {
		super(g, nom);
	}

	public JoueurAuto(GrilleNavale g) {
		super(g);

	}

	protected void retourAttaque(Coordonnee c, int etat) {
//		String res = "";
//
//		if (etat == Joueur.TOUCHE) {
//			res = " le navire est touché";
//		} else if (etat == Joueur.COULE) {
//			res = "L'ennemi a coulé un navire";
//		} else if (etat == Joueur.A_L_EAU) {
//			res = " c'est un coup dans l'eau ! ";
//		} else if (etat == Joueur.GAMEOVER) {
//			res = "Vous avez perdu !";
//		}
//
//		System.out.println("L'ennemi vous attaque en " + c + " : " + res);

	}

	protected void retourDefense(Coordonnee c, int etat) {
//		String res = "";
//
//		if (etat == Joueur.TOUCHE) {
//			res = " Vous avez touché un navire !";
//		} else if (etat == Joueur.COULE) {
//			res = "le navire est coulé";
//		} else if (etat == Joueur.A_L_EAU) {
//			res = "C'est un coup dans l'eau !";
//		} else if (etat == Joueur.GAMEOVER) {
//			res = "Vous avez gagné !";
//		}
//
//		System.out.println("Vous attaquez l'ennemi en  " + c + " : " + res);

	}

	public Coordonnee choixAttaque() {

		Coordonnee coordonneeAttaque;
		int randomLigne = (int) (Math.random() * (this.getTailleGrille()));
		int randomColonne = (int) (Math.random() * (this.getTailleGrille()));
		coordonneeAttaque = new Coordonnee(randomLigne, randomColonne);
		return coordonneeAttaque;

	}
}
