package batailleNavale;

public class Coordonnee implements Comparable<Coordonnee> {
	private int ligne;
	private int colonne;

	// permet d'obtenir une coordonnée de ligne i et de colonne j (indices Java)
	public Coordonnee(int ligne, int colonne) { // permet d'obtenir une coordonnée de ligne i et de colonne j (indices
												// Java).
		this.ligne = ligne;
		this.colonne = colonne;
	}

	// permet d'obtenir une coordonnée d'après son expression donnée par s dans le
	// système de
	// coordonnées de la bataille navale.
	public Coordonnee(String s) { // permet d'obtenir une coordonnée d'après son expression donnée par s dans le
									// système de coordonnées de la bataille navale.
		// A1 --> 0,0
		this.colonne = s.charAt(0) - 'A';
		this.ligne = Integer.parseInt(s.substring(1)) - 1;
	}

	// Retourne une String exprimant this dans le système de coordonnée de la
	// bataille navale
	// (exemple : "C6").
	public String toString() {
		return (char) ('A' + colonne) + "" + (ligne + 1);
	}

	// Accesseur en lecture pour l'indice de ligne.
	public int getLigne() {
		return this.ligne;
	}

	// Accesseur en lecture pour l'indice de colonne.
	public int getColonne() {
		return this.colonne;
	}

	// Retourne true si et seulement si this est équivalent à obj.
	public boolean equals(Object obj) {
		if (obj instanceof Coordonnee) {
			Coordonnee other = (Coordonnee) obj;
			// transtypage explicite

			return this.ligne == other.getLigne() && this.colonne == other.getColonne();
		}

		return false;
	}

	// Retourne true si et seulement si this est une coordonnée voisine
	// (verticalement ou
	// horizontalement) de c.
	public boolean voisine(Coordonnee c) {
		// sur une même ligne
		if (this.ligne == c.getLigne() && (this.colonne == c.getColonne() + 1 || this.colonne == c.getColonne() - 1)) {
			return true;
		}

		// sur une même colonne
		if (this.colonne == c.getColonne() && (this.ligne == c.getLigne() + 1 || this.ligne == c.getLigne() - 1)) {
			return true;
		}

		return false;
	}

	// Retourne le résultat de la comparaison de this et de c. Une coordonnée est
	// considérée
	// inférieure à une autre, si elle se trouve sur une ligne inférieure ou si elle
	// se trouve sur la
	// même ligne mais sur une colonne inférieure.

	public int compareTo(Coordonnee c) {
		if (this.ligne < c.getLigne()) {
			return -1;
		}

		else if (this.ligne == c.getLigne()) {
			if (this.colonne < c.getColonne()) {
				return -1;
			} else if (this.colonne == c.getColonne()) {
				return 0;
			} else {
				return 1;
			}
		} else { // (this.ligne > c.ligne)
			return 1;
		}
	}

}
