package com.vue; // Modifie cette ligne via Alt+Entrée si IntelliJ le redemande

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseListener;
import java.util.Vector;

/**
 * Un composant qui permet d'afficher des informations dans une table.
 * Ce composant peut être utilisé dans plusieurs panneaux.
 */
public class ComposantTable extends JPanel {
    private final JTable table;
    private final String[] nomsColonnes;

    /**
     * Un tableau pour indiquer si les données de la colonne doivent être centrées (true) ou non (false)
     */
    private final boolean[] donneesCentrees;

    /**
     * Constructeur pour ComposantTable.
     */
    public ComposantTable(String titre, int largeur, int hauteur, String[] nomsColonnes, boolean[] donneesCentrees) {
        this.nomsColonnes = nomsColonnes;
        this.donneesCentrees = donneesCentrees;
        this.table = new JTable();
        // this.table.setFont(Config.fonte); // Décommente si ta classe Config est bien configurée

        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createTitledBorder(titre));

        DefaultTableModel modele = new DefaultTableModel(this.nomsColonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        this.table.setModel(modele);
        this.table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.table.getTableHeader().setReorderingAllowed(false);

        if (this.donneesCentrees != null) {
            DefaultTableCellRenderer pinceauCentre = new DefaultTableCellRenderer();
            pinceauCentre.setHorizontalAlignment(JLabel.CENTER);

            for (int i = 0; i < this.nomsColonnes.length; i++) {
                if (i < this.donneesCentrees.length && this.donneesCentrees[i]) {
                    this.table.getColumnModel().getColumn(i).setCellRenderer(pinceauCentre);
                }
            }
        }

        JScrollPane scrollPane = new JScrollPane(this.table);
        scrollPane.setPreferredSize(new Dimension(largeur, hauteur));
        this.add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Constructeur (complété)
     */
    public ComposantTable(String titre, int largeur, int hauteur, String[] nomsColonnes) {
        this(titre, largeur, hauteur, nomsColonnes , null) ;
    }

    /**
     * Enregistre un écouteur de souris sur la table
     */
    public void enregistrerEcouteur(MouseListener ml) {
        this.table.addMouseListener(ml);
    }

    /**
     * Retourne l'index de la ligne qui est actuellement sélectionnée.
     */
    public int ligneSelectionnee() {
        return this.table.getSelectedRow();
    }

    /**
     * Retourne la donnée se trouvant à une ligne/colonne données en paramètres.
     */
    public String lireCase(int ligne, int colonne) {
        return (String) (((DefaultTableModel) this.table.getModel()).getDataVector().get(ligne).get(colonne));
    }

    /**
     * Met à jour les données de la table avec la matrice de données passée en paramètre.
     */
    public void mettreAJour(Vector<Vector<String>> donnees) {
        DefaultTableModel modele = (DefaultTableModel) this.table.getModel();
        modele.setDataVector(donnees, new Vector<>(java.util.Arrays.asList(this.nomsColonnes)));
    }
}