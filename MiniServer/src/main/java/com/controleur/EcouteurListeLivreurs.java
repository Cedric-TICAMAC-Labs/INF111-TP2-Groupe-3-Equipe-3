package com.controleur;

import com.gestionnaireLivraisons.Livreur;
import com.vue.InfoLivreurDialogue;
import com.vue.PanneauLivreurs;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * La classe des écouteurs de la liste (Table de ComposantTable) de livreurs.
 * En ajoutant "extends MouseAdapter", cette classe devient officiellement un écouteur de souris !
 */
public class EcouteurListeLivreurs extends MouseAdapter {

    private PanneauLivreurs panneauLivreurs;

    /**
     * Le constructeur pour un tel écouteur.
     * @param panneauLivreurs Le panneau à écouter.
     */
    public EcouteurListeLivreurs(PanneauLivreurs panneauLivreurs) {
        // On sauvegarde le panneau pour pouvoir lui poser des questions plus tard
        this.panneauLivreurs = panneauLivreurs;
    }

    /**
     * Méthode déclenchée à chaque fois que la souris clique sur la table.
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        //  On vérifie si c'est bien un double-clic
        if (e.getClickCount() == 2) {

            //  On récupère le livreur qui était sur la ligne cliquée
            Livreur livreur = this.panneauLivreurs.livreurSelectionne();

            // Par précaution, on vérifie qu'on a bien cliqué sur un vrai livreur (pas dans le vide)
            if (livreur != null) {
                // On crée la fenêtre de détails et on l'affiche
                InfoLivreurDialogue dialogue = new InfoLivreurDialogue(this.panneauLivreurs.getMiniServerUI(), livreur);

                // On centre la petite fenêtre par rapport à la grande fenêtre principale
                dialogue.setLocationRelativeTo(this.panneauLivreurs.getMiniServerUI());

                // On rend la fenêtre visible
                dialogue.setVisible(true);
            }
        }
    }
}