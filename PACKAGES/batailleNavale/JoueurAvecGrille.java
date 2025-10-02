package batailleNavale;

public abstract class JoueurAvecGrille extends Joueur {

	public JoueurAvecGrille(GrilleNavale g, String nom) {
		super(g.getTaille(), nom);
		grille = g;
	}

	public JoueurAvecGrille(GrilleNavale g) {
		super(g.getTaille());
		grille = g;
	}

	public int defendre(Coordonnee c) {
		if (grille.recoitTir(c)) ;
		if (grille.perdu()) return GAMEOVER ;
		if (grille.estCoule(c)) return COULE ;
		if (grille.estTouche(c)) return TOUCHE ;
		return A_L_EAU ;
	}

}