package com.vue;

import com.gestionnaireLivraisons.*;
import com.controleur.EcouteurListeLivreurs;
import com.observer.Observateur;
import com.observer.Observable;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

/**
 * Classe de type JPanel pour lister les livreurs enregistrés.
 */
public class PanneauLivreurs extends JPanel implements Observateur {

    private ComposantTable tableLivreurs;

    final private String[] nomsColonnes = {"Id", "Nom", "Type", "Authentifié"};
    final private boolean[] donneesCentrees = new boolean[]{true, false, true, true};

    private MiniServerUI miniServerUI;
    private GestionnaireLivraisons gestionnaireLivraisons;

    /**
     * Constructeur pour cette classe.
     *
     * @param miniServerUI                La fenêtre qui contient cette grille.
     * @param gestionnaireLivraisons Le gestionnaire de livraisons associé.
     */
    public PanneauLivreurs(MiniServerUI miniServerUI, GestionnaireLivraisons gestionnaireLivraisons) {
        this.miniServerUI = miniServerUI;
        this.gestionnaireLivraisons = gestionnaireLivraisons;

        this.setLayout(new BorderLayout());

        this.tableLivreurs = new ComposantTable("Liste des livreurs", 400, 200, nomsColonnes, donneesCentrees);
        this.add(this.tableLivreurs, BorderLayout.CENTER);

        // On s'abonne au gestionnaire pour recevoir les notifications de mise à jour
        this.gestionnaireLivraisons.ajouterObservateur(this);

        // On affiche les données une première fois
        mettreAJourTable();
    }

    /**
     * Getter pour l'attribut MiniServerUI de cette classe.
     *
     * @return La fenêtre graphique principale dans laquelle se trouve ce panneau.
     */
    public MiniServerUI getMiniServerUI() {
        return this.miniServerUI;
    }

    /**
     * Enregistrer un écouteur pour ce panneau de livreurs.
     *
     * @param ecouteurLL L'écouteur à ajouter.
     */
    public void enregisterEcouteur(EcouteurListeLivreurs ecouteurLL) {
        this.tableLivreurs.enregistrerEcouteur(ecouteurLL);
    }

    /**
     * Retourne l'objet Livreur sélectionné dans la Table,
     * Null si aucun livreur n'est sélectionné
     *
     * @return Le livreur sélectionné dans cette table.
     */
    public Livreur livreurSelectionne() {
        int ligne = this.tableLivreurs.ligneSelectionnee();
        if (ligne == -1) {
            return null;
        }

        // On récupère l'ID sous forme de chaîne, puis on le convertit en entier
        int idLivreur = Integer.parseInt(this.tableLivreurs.lireCase(ligne, 0));

        // On utilise la méthode rechercher de la liste chaînée du gestionnaire
        return this.gestionnaireLivraisons.getLivreursEnregistres().rechercher(idLivreur);
    }

    /**
     * Méthode appelée par le GestionnaireLivraisons lorsqu'il notifie ses observateurs.
     */
    @Override
    public void seMettreAJour(Observable o) {
        mettreAJourTable();
    }

    /**
     * Met à jour les données affichées dans la table.
     */
    private void mettreAJourTable() {
        Vector<Vector<String>> donnees = new Vector<>();

        // On parcourt la liste chaînée des livreurs enregistrés
        for (Livreur livreur : this.gestionnaireLivraisons.getLivreursEnregistres()) {
            Vector<String> ligne = new Vector<>();

            ligne.add(String.valueOf(livreur.getId()));
            ligne.add(livreur.getNom());

            // Pour afficher le type, on peut utiliser le nom de la classe
            // C'est une façon simple de l'afficher si Livreur n'a pas de getType()
            String typeLivreur = livreur.getClass().getSimpleName().replace("Livreur", "").toLowerCase();
            ligne.add(typeLivreur);

            // Si le livreur est dans la table des authentifiés du gestionnaire, on met un crochet
            boolean estAuthentifie = this.gestionnaireLivraisons.getLivreursAuthentifies().containsValue(livreur);
            ligne.add(estAuthentifie ? "\u2713" : "X");

            donnees.add(ligne);
        }

        this.tableLivreurs.mettreAJour(donnees);
    }
}