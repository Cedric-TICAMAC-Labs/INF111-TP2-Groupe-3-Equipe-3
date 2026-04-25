package com.vue;

import com.gestionnaireLivraisons.*;
import com.observer.Observable;
import com.observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

/**
 * La classe qui constitue la table des livraisons.
 * On ajoute "implements Observateur" pour réagir aux changements.
 */
public class PanneauLivraisons extends JPanel implements Observateur {

    private ComposantTable tableLivraisons;

    final private String[] nomsColonnes = {"Id", "Lot", "Priorité", "Tentatives", "Statut"};
    final private boolean[] donneesCentrees = {true, true, true, true, true};

    private GestionnaireLivraisons gestionnaireLivraisons;

    /**
     * Constructeur pour la classe PanneauLivraisons
     *
     * @param gestionnaireLivraisons Le gestionnaire de livraisons associé.
     */
    public PanneauLivraisons(GestionnaireLivraisons gestionnaireLivraisons) {
        this.gestionnaireLivraisons = gestionnaireLivraisons;

        // 1. Configuration de la mise en page
        this.setLayout(new BorderLayout());

        // 2. Création de notre moule ComposantTable
        this.tableLivraisons = new ComposantTable("Liste des livraisons", 400, 200, nomsColonnes, donneesCentrees);
        this.add(this.tableLivraisons, BorderLayout.CENTER);

        // 3. ABONNEMENT : On écoute le gestionnaire pour se mettre à jour
        this.gestionnaireLivraisons.ajouterObservateur(this);

        // 4. Premier affichage des données au lancement
        mettreAJourTable();
    }


    @Override
    public void seMettreAJour(Observable o) {
        mettreAJourTable(); // Redessine le tableau
    }

    /**
     * Rassemble toutes les livraisons éparpillées dans le système et les affiche.
     */
    private void mettreAJourTable() {
        Vector<Vector<String>> donnees = new Vector<>();

        //  On récupère les livraisons qui attendent
        for (Livraison livraison : this.gestionnaireLivraisons.getLivraisonsAEffectuer()) {
            donnees.add(creerLigneDonnees(livraison));
        }

        // On récupère les livraisons attribuées aux livreurs
        for (Livreur livreur : this.gestionnaireLivraisons.getLivreursEnregistres()) {
            // celles en cours
            for (Livraison livraison : livreur.getLivraisonsEnCours()) {
                donnees.add(creerLigneDonnees(livraison));
            }
            // celles terminées
            for (Livraison livraison : livreur.getLivraisonsEffectuees()) {
                donnees.add(creerLigneDonnees(livraison));
            }
        }

        // On récupère les livraisons
        for (Livraison livraison : this.gestionnaireLivraisons.getLivraisonsEchouees()) {
            donnees.add(creerLigneDonnees(livraison));
        }

        // On envoie le grand paquet de données à notre composant visuel
        this.tableLivraisons.mettreAJour(donnees);
    }

    /**
     * Petite méthode utilitaire pour éviter de répéter du code.
     * Transforme un objet Livraison en une ligne de texte pour le tableau.
     */
    private Vector<String> creerLigneDonnees(Livraison livraison) {
        Vector<String> ligne = new Vector<>();
        ligne.add(String.valueOf(livraison.getId()));
        ligne.add(String.valueOf(livraison.getLot()));
        ligne.add(livraison.getPriorite().toString());
        ligne.add(String.valueOf(livraison.getTentative()));

        // On nettoie un peu le statut (ex: "EN_ATTENTE" devient "EN ATTENTE")
        String statutPropre = livraison.getStatut().toString().replace("_", " ");
        ligne.add(statutPropre);

        return ligne;
    }
}