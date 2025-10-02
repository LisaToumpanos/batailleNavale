package batailleNavale;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.Color;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JSpinner;
import javax.swing.JFormattedTextField;
import javax.swing.border.LineBorder;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.JLabel;
import javax.swing.JTextPane;
import java.awt.Font;
import javax.swing.JToolBar;
import javax.swing.JSplitPane;
import javax.swing.JRadioButton;
import javax.swing.BoxLayout;
import java.awt.FlowLayout;
import javax.swing.SpringLayout;
import org.eclipse.wb.swing.FocusTraversalOnArray;
import java.awt.Component;
import java.awt.SystemColor;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.ButtonGroup;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BatailleNavale {

	private JFrame frmBatailleNavale;
	private JTextField nomJoueur1;
	private JTextField nomJoueur2;
	private JTextField TailleGrille;
	//------ partie ajouté
	private Joueur joueur1, joueur2;
	private int tailleGrille;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private final ButtonGroup buttonGroup_1 = new ButtonGroup();
	private JRadioButton j1Auto;
	private JRadioButton j1Graphique;
	private JRadioButton j1Texte;
	private JRadioButton j2Graphique;
	private JRadioButton j2Texte;
	private JRadioButton j2Auto;
	Joueur j1;
	Joueur j2;

	private void demarrerPartie() {
	new Thread() {
		public void run() {
		j1.jouerAvec(j2);
		   }
		  }.start();
		}
		//---

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BatailleNavale window = new BatailleNavale();
					window.frmBatailleNavale.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */

	public BatailleNavale() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmBatailleNavale = new JFrame();
		frmBatailleNavale.setTitle("Bataille Navale");
		frmBatailleNavale.setBounds(100, 100, 406, 453);
		frmBatailleNavale.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel panelTOP = new JPanel();
		frmBatailleNavale.getContentPane().add(panelTOP, BorderLayout.NORTH);
		panelTOP.setLayout(new BoxLayout(panelTOP, BoxLayout.X_AXIS));

		JLabel lblNewLabel = new JLabel("Taille de grille");
		lblNewLabel.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
		panelTOP.add(lblNewLabel);

		TailleGrille = new JTextField();
		panelTOP.add(TailleGrille);
		TailleGrille.setColumns(10);

		JPanel panelBOTOM = new JPanel();
		frmBatailleNavale.getContentPane().add(panelBOTOM, BorderLayout.SOUTH);

		JButton btnNewButton = new JButton("Lancer la partie");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Bouton lancer la partie

				// On récupère nos variables
				int taille = Integer.parseInt(TailleGrille.getText());
				String nomJ1 = nomJoueur1.getText();
				String nomJ2 = nomJoueur2.getText();
				String j1Type = (j1Graphique.isSelected())?"Graphique":((j1Texte.isSelected())?"Texte":"Auto");
				String j2Type = (j2Graphique.isSelected())?"Graphique":((j2Texte.isSelected())?"Texte":"Auto");

				// On vérifie que les conditions de jeu sont respectées
				boolean jouable = true;

				if (taille < 8 || taille > 26) {
					System.out.println("Merci de saisir une grille de taille minimale 8 et de taille maximale 26");
					jouable = false;
				}

				if (nomJ1 == "" || nomJ2 == "") {
					System.out.println("Merci de saisir un nom d'au moins 1 caractère pour chaque joueur");
					jouable = false;
				}

				if (j1Type == "Auto" && j2Type == "Auto") {
					System.out.println("Merci de sélectionner au moins un joueur réel");
					jouable = false;
				}

				if (j1Type == "Texte" && j2Type == "Texte") {
					System.out.println("Deux joueurs textes ne peuvent pas s'affronter");
					jouable = false;
				}

				if (jouable) {
					// On instancie tout

					int[] taillesNavires = {2,3,3,4,5};

					if (j1Type == "Graphique") {
						GrilleNavaleGraphique grilleDefense = new GrilleNavaleGraphique(taille);
						GrilleGraphique grilleTirs = new GrilleGraphique(taille);
						grilleDefense.placementAuto(taillesNavires);
						j1 = new JoueurGraphique(grilleDefense, grilleTirs, nomJ1);
						FenetreJoueur f = new FenetreJoueur(nomJ1, grilleTirs, grilleDefense.getGrilleGraphique());
						f.pack();
						f.setVisible(true);
						f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

					}
					else if (j1Type == "Texte") {
						GrilleNavale g = new GrilleNavale(taille, taillesNavires);
						j1 = new JoueurTexte(g, nomJ1);
					}
					else {
						GrilleNavale g = new GrilleNavale(taille, taillesNavires);
						j1 = new JoueurAuto(g, nomJ1);
					}

					if (j2Type == "Graphique") {
						GrilleNavaleGraphique grilleDefense = new GrilleNavaleGraphique(taille);
						GrilleGraphique grilleTirs = new GrilleGraphique(taille);
						grilleDefense.placementAuto(taillesNavires);
						j2 = new JoueurGraphique(grilleDefense, grilleTirs, nomJ2);
						FenetreJoueur f = new FenetreJoueur(nomJ2, grilleTirs, grilleDefense.getGrilleGraphique());
						f.pack();
						f.setVisible(true);
						f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
					}
					else if (j2Type == "Texte") {
						GrilleNavale g = new GrilleNavale(taille, taillesNavires);
						j2 = new JoueurTexte(g, nomJ2);
					}
					else {
						GrilleNavale g = new GrilleNavale(taille, taillesNavires);
						j2 = new JoueurAuto(g, nomJ2);
					}

					//On lance la partie
					demarrerPartie();
				}
				// -------------------------------------------
			}
		});
		panelBOTOM.setLayout(new BorderLayout(0, 0));
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 11));
		btnNewButton.setForeground(SystemColor.activeCaptionText);
		panelBOTOM.add(btnNewButton);

		JPanel panelCentre = new JPanel();
		frmBatailleNavale.getContentPane().add(panelCentre, BorderLayout.CENTER);
		panelCentre.setLayout(new GridLayout(0, 1, 0, 0));

		JPanel panelCentreHaut = new JPanel();
		panelCentre.add(panelCentreHaut);
		panelCentreHaut.setLayout(new GridLayout(2, 1, 0, 0));

		JPanel joueur1 = new JPanel();
		joueur1.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Joueur 1 ", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		joueur1.setBackground(SystemColor.menu);
		joueur1.setForeground(new Color(192, 192, 192));
		panelCentreHaut.add(joueur1);
		SpringLayout sl_joueur1 = new SpringLayout();
		joueur1.setLayout(sl_joueur1);

		JLabel lblNewLabel_1 = new JLabel("Nom : ");
		sl_joueur1.putConstraint(SpringLayout.WEST, lblNewLabel_1, 10, SpringLayout.WEST, joueur1);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		joueur1.add(lblNewLabel_1);

		nomJoueur1 = new JTextField();
		sl_joueur1.putConstraint(SpringLayout.NORTH, nomJoueur1, -1, SpringLayout.NORTH, lblNewLabel_1);
		sl_joueur1.putConstraint(SpringLayout.WEST, nomJoueur1, 6, SpringLayout.EAST, lblNewLabel_1);
		sl_joueur1.putConstraint(SpringLayout.EAST, nomJoueur1, -20, SpringLayout.EAST, joueur1);
		joueur1.add(nomJoueur1);
		nomJoueur1.setColumns(10);

		j1Auto = new JRadioButton("Joueur Auto");
		buttonGroup.add(j1Auto);
		j1Auto.setFont(new Font("Tahoma", Font.PLAIN, 13));
		sl_joueur1.putConstraint(SpringLayout.WEST, j1Auto, 0, SpringLayout.WEST, joueur1);
		j1Auto.setHorizontalAlignment(SwingConstants.CENTER);
		joueur1.add(j1Auto);

		j1Graphique = new JRadioButton("Joueur graphique");
		sl_joueur1.putConstraint(SpringLayout.SOUTH, lblNewLabel_1, -18, SpringLayout.NORTH, j1Graphique);
		sl_joueur1.putConstraint(SpringLayout.WEST, j1Graphique, 0, SpringLayout.WEST, j1Auto);
		buttonGroup.add(j1Graphique);
		j1Graphique.setFont(new Font("Tahoma", Font.PLAIN, 13));
		joueur1.add(j1Graphique);

		j1Texte = new JRadioButton("Joueur Texte");
		sl_joueur1.putConstraint(SpringLayout.SOUTH, j1Graphique, -5, SpringLayout.NORTH, j1Texte);
		buttonGroup.add(j1Texte);
		j1Texte.setFont(new Font("Tahoma", Font.PLAIN, 13));
		sl_joueur1.putConstraint(SpringLayout.SOUTH, j1Texte, -37, SpringLayout.SOUTH, joueur1);
		sl_joueur1.putConstraint(SpringLayout.NORTH, j1Auto, 6, SpringLayout.SOUTH, j1Texte);
		sl_joueur1.putConstraint(SpringLayout.WEST, j1Texte, 0, SpringLayout.WEST, joueur1);
		joueur1.add(j1Texte);
		joueur1.setFocusTraversalPolicy(new FocusTraversalOnArray(new Component[]{lblNewLabel_1, nomJoueur1, j1Auto, j1Graphique, j1Texte}));

		JPanel panelCentreBas = new JPanel();
		panelCentreBas.setForeground(new Color(192, 192, 192));
		panelCentreBas.setBackground(SystemColor.menu);
		panelCentreBas.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Joueur 2 : ", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panelCentreHaut.add(panelCentreBas);
		SpringLayout sl_panelCentreBas = new SpringLayout();
		panelCentreBas.setLayout(sl_panelCentreBas);

		j2Texte = new JRadioButton("Joueur Texte");
		buttonGroup_1.add(j2Texte);
		j2Texte.setFont(new Font("Tahoma", Font.PLAIN, 13));
		panelCentreBas.add(j2Texte);

		j2Auto = new JRadioButton("Joueur Auto");
		buttonGroup_1.add(j2Auto);
		j2Auto.setFont(new Font("Tahoma", Font.PLAIN, 13));
		sl_panelCentreBas.putConstraint(SpringLayout.WEST, j2Texte, 0, SpringLayout.WEST, j2Auto);
		sl_panelCentreBas.putConstraint(SpringLayout.SOUTH, j2Texte, -6, SpringLayout.NORTH, j2Auto);
		sl_panelCentreBas.putConstraint(SpringLayout.WEST, j2Auto, 0, SpringLayout.WEST, panelCentreBas);
		sl_panelCentreBas.putConstraint(SpringLayout.SOUTH, j2Auto, -10, SpringLayout.SOUTH, panelCentreBas);
		panelCentreBas.add(j2Auto);

		j2Graphique = new JRadioButton("Joueur graphique");
		buttonGroup_1.add(j2Graphique);
		j2Graphique.setFont(new Font("Tahoma", Font.PLAIN, 13));
		sl_panelCentreBas.putConstraint(SpringLayout.WEST, j2Graphique, 0, SpringLayout.WEST, j2Texte);
		sl_panelCentreBas.putConstraint(SpringLayout.SOUTH, j2Graphique, -2, SpringLayout.NORTH, j2Texte);
		panelCentreBas.add(j2Graphique);

		JLabel lblNewLabel_3 = new JLabel("Nom : ");
		sl_panelCentreBas.putConstraint(SpringLayout.WEST, lblNewLabel_3, 10, SpringLayout.WEST, panelCentreBas);
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.LEFT);
		sl_panelCentreBas.putConstraint(SpringLayout.SOUTH, lblNewLabel_3, -19, SpringLayout.NORTH, j2Graphique);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 13));
		panelCentreBas.add(lblNewLabel_3);

		nomJoueur2 = new JTextField();
		sl_panelCentreBas.putConstraint(SpringLayout.WEST, nomJoueur2, 6, SpringLayout.EAST, lblNewLabel_3);
		sl_panelCentreBas.putConstraint(SpringLayout.SOUTH, nomJoueur2, -16, SpringLayout.NORTH, j2Graphique);
		sl_panelCentreBas.putConstraint(SpringLayout.EAST, nomJoueur2, -16, SpringLayout.EAST, panelCentreBas);
		panelCentreBas.add(nomJoueur2);
		nomJoueur2.setColumns(10);// ajout partie par defaut
		nomJoueur1.setText("Joueur 1");
		nomJoueur2.setText("Joueur 2");
		TailleGrille.setText("10");
		j1Auto.setSelected(true);
		j2Auto.setSelected(true);
	}
}
