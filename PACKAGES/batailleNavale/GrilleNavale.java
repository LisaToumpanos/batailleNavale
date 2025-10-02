package batailleNavale;

import java.util.Random;

public class GrilleNavale {
	private Navire[] navires;
	private int nbNavires;
	private int taille;
	private Coordonnee[] tirsRecus;
	private int nbTirsRecus;

//	permet d'obtenir une grille navale de taille taille dans laquelle ont été placés
//	automatiquement taillesNavires.length navires dont les tailles sont données dans
//	taillesNavires
	public GrilleNavale(int taille, int[] taillesNavires) {
		this.taille = taille;
		this.nbNavires = taillesNavires.length;
		this.navires = new Navire[0];
		// appeler la méthode de placement
		this.placementAuto(taillesNavires);
		this.tirsRecus = new Coordonnee[taille * taille];
		this.nbTirsRecus = 0;
	}

//	permet d'obtenir une grille navale vide de taille taille pouvant accueillir jusqu'à nbNavires.
	public GrilleNavale(int taille, int nbNavires) {
		this.taille = taille;
		this.nbNavires = nbNavires;
		this.navires = new Navire[0];
		this.tirsRecus = new Coordonnee[taille * taille];
		this.nbTirsRecus = 0;
	}

//	Retourne une String représentant this.
	public String toString() {
		String res = "   ";

		// Boucle pour afficher les colonnes (A, B, ..., J)
		for (int m = 0; m < taille; m++) {
			res += (char) ('A' + m) + " ";
		}

		for (int i = 0; i < taille; i++) {
			if (i + 1 <= 26) {
				res += "\n";
				res += (((i + 1) < 10) ? " " : "") + (i + 1) + " "; // Ajoute un espace supplémentaire pour les numéros
																	// de ligne inférieurs à 10
			} else {
				res += (i + 1) + " ";
			}

			for (int j = 0; j < taille; j++) {
				Coordonnee c = new Coordonnee(i, j);
				char signe = '.'; // Symbole par défaut pour une case vide

				for (int k = 0; k < navires.length; k++) {
					if (navires[k] != null) {
						if (navires[k].contient(c)) {
							if (navires[k].estTouche(c)) {
								signe = 'X'; // Partie touchée d'un navire
							} else {
								signe = '#'; // Navire non touché
							}
							break;
						}
					}
				}

				if (estDansTirsRecus(c) && signe == '.') {
					signe = 'O'; // Tir dans l'eau
				}

				res += signe + " ";
			}
		}
		return res;
	}

//	Accesseur en lecture.
	public int getTaille() {
		return taille;
	}

//	Retourne true après avoir ajouté n à this si cet ajout est possible. L'ajout est impossible si
//	n touche ou chevauche un navire déjà présent dans this, ou encore si n dépasse les limites de this.
	public boolean ajouteNavire(Navire n) {

		if (navires.length == nbNavires)
			return false;

		if (n.getDebut().getLigne() < 0 || n.getDebut().getColonne() < 0 || n.getFin().getLigne() >= this.taille
				|| n.getFin().getColonne() >= this.taille) {
			return false;
		}

		for (int i = 0; i < navires.length; i++) {
			if (navires[i].chevauche(n) || navires[i].touche(n)) {
				return false;
			}
		}

		Navire[] navires2 = new Navire[navires.length + 1];

		for (int i = 0; i < navires.length; i++) {
			navires2[i] = navires[i];
		}

		navires2[navires.length] = n;
		navires = navires2;
		return true;
	}

//	Place automatiquement et aléatoirement taillesNavires.length navires dont les
//	tailles sont données dans taillesNavire.
	public void placementAuto(int[] taillesNavires) {

		if (navires.length + taillesNavires.length <= nbNavires) {
			for (int i = 0; i < taillesNavires.length;) {
				int rand1 = (int) (taille * Math.random());
				int rand2 = (int) (taille * Math.random());
				Coordonnee point = new Coordonnee(rand1, rand2);
				boolean verticale = new Random().nextBoolean();
				Navire testNavire = new Navire(point, taillesNavires[i], verticale);
				if (this.ajouteNavire(testNavire))
					i++;
			}
		}
	}

//	Retourne true si et seulement si c est dans this.
	private boolean estDansGrille(Coordonnee c) {
		if (c.getLigne() >= 0 && c.getLigne() < taille && c.getColonne() >= 0 && c.getColonne() < taille) {
			return true;
		}
		return false;
	}

//	Retourne true si et seulement si c correspond à un tir reçu par this.
	private boolean estDansTirsRecus(Coordonnee c) {
		for (int i = 0; i < nbTirsRecus; i++) {
			if (tirsRecus[i].equals(c)) {
				return true;
			}
		}
		return false;
	}

//	Ajoute c aux tirs reçus de this si nécessaire. Retourne true si et seulement si this est modifié.
	private boolean ajouteDansTirsRecus(Coordonnee c) {
		if (estDansTirsRecus(c))
			return false;
		else {
			for (int i = 0; i < this.navires.length; i++) {
				if (this.navires[i].contient(c))
					this.navires[i].recoitTir(c);
			}
			tirsRecus[nbTirsRecus] = c;
			nbTirsRecus++;
			return true;
		}
	}

//	Ajoute c aux tirs reçus de this si nécessaire. Retourne true si et seulement si c ne
//	correspondait pas déjà à un tir reçu et a permis de toucher un navire de this.
	public boolean recoitTir(Coordonnee c) {

		boolean res = ajouteDansTirsRecus(c);
		res = res && this.estTouche(c);
		return res;
	}

//	Retourne true si et seulement si un des navires présents dans this a été touché en c.
	public boolean estTouche(Coordonnee c) {
		if (this.estDansTirsRecus(c)) { // c est dans TirsRecus
			for (int i = 0; i < this.navires.length; i++) {
				if (this.navires[i].contient(c)) {
					return true; // Un navire a été touché en c
				}
			}
		}
		return false;
	}

//	Retourne true si et seulement si c correspond à un tir reçu dans l'eau par this.
	public boolean estALEau(Coordonnee c) {
		return this.estDansTirsRecus(c) && !this.estTouche(c); // c correspond à un tir reçu mais aucun navire n'a été
																// touché
	}

//	Retourne true si et seulement si un des navires présents dans this a été touché en c et est coulé.
	public boolean estCoule(Coordonnee c) {
		for (int i = 0; i < this.navires.length; i++) {
			if (this.navires[i].contient(c) && this.navires[i].estCoule()) {
				return true; // Un navire a été touché en c et est coulé
			}
		}
		return false;
	}

//	Retourne true si et seulement si tous les navires de this ont été coulés.
	public boolean perdu() {

		for (int i = 0; i < this.navires.length; i++) {
			if (!this.navires[i].estCoule()) {
				return false;
			}
		}
		return true; // Tous les navires sont coulés
	}
}