package com.vue;

import com.gestionnaireLivraisons.*;
import com.observer.Observateur;
import com.observer.Observable;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Iterator;
import java.util.Vector;

/**
 * Classe qui affiche la boite de dialogue pour les informations d'un livreur.
 * On hérite de JDialog pour en faire une fenêtre, et on implémente Observateur pour la mise à jour
 */
public class InfoLivreurDialogue extends JDialog implements Observateur {

    private Livreur livreur;

    private ComposantTable grilleLivraisonsEnCours;
    private ComposantTable grilleLivraisonsEffectuees;

    /**
     * Le constructeur de cette boite de dialogue.
     */
    public InfoLivreurDialogue(MiniServerUI miniServerUI, Livreur livreur) {
        // Appelle le constructeur
        super(miniServerUI, "Informations livreur", true);
        this.livreur = livreur;

        // Le dialogue s'abonne au livreur
        this.livreur.ajouterObservateur(this);

        // Construction visuelle de la fenêtre
        initialiserComposants();

        // Ajuste la taille de la fenêtre à son contenu et définit sa taille par défaut
        this.pack();
        this.setSize(750, 350);
    }

    /**
     * Afficher la boite de dialogue contenant les infos du livreur.
     */
    private void initialiserComposants() {
        this.setLayout(new BorderLayout(10, 10));

        // Panneau de gauche
        JPanel panneauInfos = new JPanel(new GridLayout(4, 1, 5, 5));
        panneauInfos.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 20));

        panneauInfos.add(new JLabel("Id : " + this.livreur.getId()));
        panneauInfos.add(new JLabel("Nom : " + this.livreur.getNom()));

        // On récupère le type de véhicule
        String typeLivreur = this.livreur.getClass().getSimpleName().replace("Livreur", "").toLowerCase();
        panneauInfos.add(new JLabel("Type : " + typeLivreur));
        panneauInfos.add(new JLabel("Capacité : " + this.livreur.capaciteLivraison()));

        this.add(panneauInfos, BorderLayout.WEST);

        // Panneau central
        JPanel panneauTables = new JPanel(new GridLayout(1, 2, 10, 10));

        String[] colonnes = {"Id", "Lot", "Priorité", "Tentatives"};
        // Création des deux tableaux en réutilisant notre ComposantTable de la question
        this.grilleLivraisonsEnCours = new ComposantTable("Livraisons en cours", 250, 200, colonnes);
        this.grilleLivraisonsEffectuees = new ComposantTable("Livraisons effectuées", 250, 200, colonnes);

        panneauTables.add(grilleLivraisonsEnCours);
        panneauTables.add(grilleLivraisonsEffectuees);

        this.add(panneauTables, BorderLayout.CENTER);

        // Panneau du bas
        JPanel panneauBas = new JPanel();
        JButton btnFermer = new JButton("Fermer");

        // Action du bouton avec une classe anonyme (lambda) pour fermer la fenêtre
        btnFermer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Ferme et détruit la boîte de dialogue
            }
        });

        panneauBas.add(btnFermer);
        this.add(panneauBas, BorderLayout.SOUTH);

        // 4. On charge les données initiales dans les grilles
        mettreAJourGrilles();
    }

    /**
     * Prépare les données à afficher pour une liste de livraisons.
     */
    private Vector<Vector<String>> calculerDonnees(IListeLivraisons livraisons) {
        Vector<Vector<String>> donnees = new Vector<>();

        // On vérifie que la liste n'est pas nulle
        if (livraisons == null) return donnees;

        // On parcourt les livraisons via l'itérateur
        for (Livraison livraison : livraisons) {
            Vector<String> ligne = new Vector<>();
            ligne.add(String.valueOf(livraison.getId()));
            ligne.add(String.valueOf(livraison.getLot()));
            ligne.add(livraison.getPriorite().toString());
            ligne.add(String.valueOf(livraison.getTentative()));
            donnees.add(ligne);
        }
        return donnees;
    }

    /**
     * Méthode de l'interface Observateur appelée quand le livreur change d'état
     */
    @Override
    public void seMettreAJour(Observable o) {
        mettreAJourGrilles();
    }

    /**
     * Méthode utilitaire pour rafraîchir les deux grilles.
     */
    private void mettreAJourGrilles() {
        // Met à jour la table des livraisons en cours
        Vector<Vector<String>> donneesEnCours = calculerDonnees(this.livreur.getLivraisonsEnCours());
        this.grilleLivraisonsEnCours.mettreAJour(donneesEnCours);

        // Met à jour la table des livraisons effectuées
        Vector<Vector<String>> donneesEffectuees = calculerDonnees(this.livreur.getLivraisonsEffectuees());
        this.grilleLivraisonsEffectuees.mettreAJour(donneesEffectuees);
    }
}