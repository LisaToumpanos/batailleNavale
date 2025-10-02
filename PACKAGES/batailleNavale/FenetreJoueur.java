package batailleNavale;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.GridLayout;
import javax.swing.border.TitledBorder;

public class FenetreJoueur extends JFrame {

	public FenetreJoueur() {
		this("Nom du joueur", new GrilleGraphique(10), new GrilleGraphique(10));

	}

	public FenetreJoueur(String nom, GrilleGraphique gTirs, GrilleGraphique gDef) {
		this.setTitle(nom);
		getContentPane().setName(nom);
		getContentPane().setLayout(new GridLayout(1, 2, 0, 0));

		JPanel pTir = gTirs;
		pTir.setBorder(new TitledBorder(null, "Grille de tir", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(pTir);

		JPanel pDefense = gDef;
		pDefense.setBorder(new TitledBorder(null, "Grille de d\u00E9fense", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(pDefense);
	}
}