package batailleNavale;

public class Navire {
	private Coordonnee debut;
	private Coordonnee fin;
	private Coordonnee[] partiesTouchees;
	private int nbTouchees;

	// permet d'obtenir un navire débutant en debut et de taille longueur. Ce navire
	// est disposé verticalement si estVertical vaut true, horizontalement sinon.
	public Navire(Coordonnee debut, int longueur, boolean estVertical) {
		this.debut = debut;
		partiesTouchees = new Coordonnee[longueur];
		if (!estVertical)
			fin = new Coordonnee(debut.getLigne(), debut.getColonne() + longueur - 1);
		else
			fin = new Coordonnee(debut.getLigne() + longueur - 1, debut.getColonne());
	}

	// Retourne une String représentant this. On souhaite obtenir une représentation
	// de la forme "Navire(B1, 4, horizontal)"
	public String toString() {
		int longueur;
		if (debut.getColonne() == fin.getColonne()) {
			longueur = fin.getLigne() - debut.getLigne() + 1;
			return "Navire(" + debut.toString() + ", " + longueur + ", vertical)";
		} else {
			longueur = fin.getColonne() - debut.getColonne() + 1;
			return "Navire(" + debut.toString() + ", " + longueur + ", hortizontal)";

		}
	}

	// Accesseur en lecture.
	public Coordonnee getDebut() {
		return this.debut;
	}

	// Accesseur en lecture.
	public Coordonnee getFin() {
		return this.fin;
	}

	// Retourne true si et seulement si this occupe c.
	public boolean contient(Coordonnee c) {
		if (debut.getLigne() == fin.getLigne() && debut.getLigne() == c.getLigne()
				&& c.getColonne() >= debut.getColonne() && c.getColonne() <= fin.getColonne()) {
			return true;
		}
		if (debut.getColonne() == fin.getColonne() && debut.getColonne() == c.getColonne()
				&& c.getLigne() >= debut.getLigne() && c.getLigne() <= fin.getLigne()) {
			return true;
		}
		return false;

	}

	// Retourne true si et seulement si this est adjacent à n. L'adjacence par la
	// diagonale ne compte pas.
	public boolean touche(Navire n) {
		if ((fin.getLigne() >= n.getDebut().getLigne() && debut.getLigne() <= n.getFin().getLigne()) ||
		// teste si les navires sont alignés horizontalement
				(fin.getColonne() >= n.getDebut().getColonne() && debut.getColonne() <= n.getFin().getColonne())
		// teste si les navires sont alignés verticalement
		)
		// Nous avons garanti que les navires étaient alignés
		{

			if (fin.getLigne() + 1 == n.getDebut().getLigne() || // teste si n est collé
																	// en-dessous de this
					debut.getLigne() == n.getFin().getLigne() + 1 || // teste si n est collé
																		// au-dessus de this
					fin.getColonne() + 1 == n.getDebut().getColonne() || // teste si n est collé
																			// à droite de this
					debut.getColonne() == n.getFin().getColonne() + 1 // test si n est collé
																		// à gauche de this
			)
				return true;

		}
		return false;
	}

	// Retourne true si et seulement si this chevauche n, c'est-à-dire que this et n
	// occupent au moins une coordonnée en commun
	public boolean chevauche(Navire n) {
		// Retourne true si et seulement si this chevauche n, c'est-à-dire que this et n
		// occupent au moins une coordonnée en commun.
		int longueur;
		Coordonnee d = debut;
		if (this.debut.getColonne() == this.fin.getColonne()) {
			longueur = this.fin.getLigne() - this.debut.getLigne() + 1;
			for (int i = 0; i < longueur; i++) {
				if (n.contient(d))
					return true;
				d = new Coordonnee(d.getLigne() + 1, d.getColonne());

			}
		} else {
			longueur = this.fin.getColonne() - this.debut.getColonne() + 1;
			for (int i = 0; i < longueur; i++) {
				if (n.contient(d))
					return true;
				d = new Coordonnee(d.getLigne(), d.getColonne() + 1);
			}

		}
		return false;
	}

	// Retourne true si et seulement si this contient c. Dans ce cas, c est ajoutée
	// aux parties touchées si nécessaire.
	public boolean recoitTir(Coordonnee c) {
		if (this.contient(c)) {
			for (int i = 0; i < nbTouchees; i++) {
				if (c.equals(partiesTouchees[i]))
					return true;
			}
			nbTouchees++;
			partiesTouchees[nbTouchees - 1] = c;
			return true;
		}
		return false;
	}

	// Retourne true si et seulement si this a été touché par un tir en c.
	public boolean estTouche(Coordonnee c) {
		for (int i = 0; i < nbTouchees; i++) {
			if (partiesTouchees[i].equals(c)) {
				return true;
			}
		}
		return false;
	}

	// Retourne true si et seulement si this a au moins une partie touchée.
	public boolean estTouche() {
		// Retourne true si et seulement si this a au moins une partie touchée
		if (nbTouchees >= 1) {
			return true;
		}
		return false;
	}

	// Retourne true si et seulement si this est coulé, c'est-à-dire que toutes ses
	// parties ont été touchées.
	public boolean estCoule() {
		return nbTouchees == partiesTouchees.length;
	}
}
