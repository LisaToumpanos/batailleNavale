package batailleNavale;

import java.awt.Color;
import java.awt.Color.*;

public class GrilleNavaleGraphique extends GrilleNavale {
	private GrilleGraphique grille;

	public GrilleNavaleGraphique(int taille) {
		super(taille, 26);
		this.grille = new GrilleGraphique(taille);
		this.grille.setClicActive(false);
	}

	public GrilleGraphique getGrilleGraphique() {
		return this.grille;
	}

public boolean ajouteNavire(Navire n) {

		if (super.ajouteNavire(n)) {
		this.grille.colorie(n.getDebut(), n.getFin(), Color.GREEN);
		return true;
		}

	return false;
}

public boolean recoitTir(Coordonnee c) {

		super.recoitTir(c);
		if (super.estTouche(c)) {
		this.grille.colorie(c, Color.RED);
		return true;
	}
	else this.grille.colorie(c, Color.BLUE);
	return false;
}

}
