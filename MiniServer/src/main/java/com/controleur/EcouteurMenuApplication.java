package com.controleur;

import com.vue.MiniServerUI;
import com.vue.AjoutLivraisonDialogue;
import com.vue.StatistiquesDialogue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ecouteur pour les items "Ajouter Livraison" et "Statistiques" du Menu Application de la barre de menu.
 * On ajoute "implements ActionListener" pour capter les clics !
 */
public class EcouteurMenuApplication implements ActionListener {

    final private MiniServerUI miniServerUI;

    public EcouteurMenuApplication(MiniServerUI miniServerUI) {
        this.miniServerUI = miniServerUI;
    }

    /**
     * Cette méthode est déclenchée à chaque fois qu'on clique sur un bouton du menu surveillé.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // On demande : "Quel est le mot de passe du bouton qui vient d'être cliqué ?"
        String commande = e.getActionCommand();

        // Si on a cliqué sur "Ajouter Livraison"
        if (commande.equals("AJOUTER")) {
            // On crée la fenêtre d'ajout
            AjoutLivraisonDialogue dialogueAjout = new AjoutLivraisonDialogue(this.miniServerUI, this.miniServerUI.getGestionnaireLivraisons());

            // On la centre par rapport à la grande fenêtre et on l'affiche
            dialogueAjout.setLocationRelativeTo(this.miniServerUI);
            dialogueAjout.setVisible(true);
        }
        // Si on a cliqué sur "Statistiques"
        else if (commande.equals("STATS")) {
            // On crée la fenêtre des stats
            StatistiquesDialogue dialogueStats = new StatistiquesDialogue(this.miniServerUI, this.miniServerUI.getGestionnaireLivraisons());

            // On la centre et on l'affiche
            dialogueStats.setLocationRelativeTo(this.miniServerUI);
            dialogueStats.setVisible(true);
        }
    }
}