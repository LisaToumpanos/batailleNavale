package batailleNavale;

import java.util.Scanner;

public class JoueurTexte extends JoueurAvecGrille {
	private Scanner scanner;

	public JoueurTexte(GrilleNavale g, String nom) {
		super(g, nom);
		scanner = new Scanner(System.in);
	}

	public JoueurTexte(GrilleNavale g) {
		this(g, "Joueur");

	}

	protected void retourAttaque(Coordonnee c, int etat) {
		String res = "";

		if (etat == Joueur.TOUCHE) {
			res = " Vous avez touché un navire !";
		} else if (etat == Joueur.COULE) {
			res = " Le navire est coulé";
		} else if (etat == Joueur.A_L_EAU) {
			res = " C'est un coup dans l'eau !";
		} else if (etat == Joueur.GAMEOVER) {
			res = " Vous avez gagné !";
		}

		System.out.println(res);
	}
	
	protected void retourDefense(Coordonnee c, int etat) {
		String res = "";

		if (etat == Joueur.TOUCHE) {
			res = "le navire est touché";
		} else if (etat == Joueur.COULE) {
			res = "l'ennemi a coulé un navire";
		} else if (etat == Joueur.A_L_EAU) {
			res = "c'est un coup dans l'eau ! ";
		} else if (etat == Joueur.GAMEOVER) {
			res = "vous avez perdu !";
		}

		System.out.println(" L'ennemi vous attaque en " + c + " : " + res);
	}

	public Coordonnee choixAttaque() {
		System.out.println(" Grille de défense");
		System.out.println(this.getGrille().toString());
		System.out.println();
		System.out.println(" Grille d'attaque");
		String gdef = this.getAdversaire().getGrille().toString();
		for (int i = 0; i < gdef.length(); i++)
			System.out.print(gdef.charAt(i) == '#' ? '.' : gdef.charAt(i));
		System.out.println();
		System.out.print("\n Veuillez saisir les coordonnée à attaquer : ");
		String cord = scanner.next();
		int tailleG = super.getGrille().getTaille();
		while (cord.length() < 2 || !estConvertible(cord.substring(1)) || cord.charAt(0) - 'A' < 0
				|| cord.charAt(0) - 'A' > tailleG - 1 || Integer.parseInt(cord.substring(1)) < 1
				|| Integer.parseInt(cord.substring(1)) > tailleG) {
			System.out.println("Coup invalide.");
			System.out.print("Veuillez saisir les coordonnée à attaquer : ");
			cord = scanner.next();
		}
		return new Coordonnee(cord);
	}

	public static boolean estConvertible(String chaine) {
		try {
			Integer.parseInt(chaine);
			return true;
		} catch (NumberFormatException e) {

			return false;
		}
	}

}