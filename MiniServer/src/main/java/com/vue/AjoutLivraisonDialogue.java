package com.vue;

import com.gestionnaireLivraisons.GestionnaireLivraisons;
import com.gestionnaireLivraisons.Priorite;
import com.gestionnaireLivraisons.Livraison;
import com.gestionnaireLivraisons.Statut;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe pour les boites de dialogues d'ajout d'une livraison.
 */
public class AjoutLivraisonDialogue extends JDialog {
    final private MiniServerUI miniServerUI;
    final private GestionnaireLivraisons gestionnaireLivraisons;

    /**
     * Le constructeur pour la boite de dialogue d'ajout d'une livraison.
     */
    public AjoutLivraisonDialogue(MiniServerUI miniServerUI, GestionnaireLivraisons gestionnaireLivraisons) {
        super(miniServerUI, "Ajout d'une livraison", true);
        this.miniServerUI = miniServerUI;
        this.gestionnaireLivraisons = gestionnaireLivraisons;
        this.initialiserComposants();
    }

    /**
     * Affichage et gestion de la boite de dialogue pour l'ajout d'une livraison.
     */
    public void initialiserComposants() {
        // Configuration principale de la fenêtre
        this.setLayout(new BorderLayout(10, 10));

        // 2. Le formulaire au centre (GridLayout 2 lignes, 2 colonnes)
        JPanel panneauFormulaire = new JPanel(new GridLayout(2, 2, 10, 10));
        panneauFormulaire.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Marges esthétiques

        // Ligne 1 : Le Lot
        panneauFormulaire.add(new JLabel("Lot :"));
        JTextField champLot = new JTextField();
        panneauFormulaire.add(champLot);

        // La Priorité (On utilise les valeurs de l'enum Priorite
        panneauFormulaire.add(new JLabel("Priorité :"));
        JComboBox<Priorite> comboPriorite = new JComboBox<>(Priorite.values());
        panneauFormulaire.add(comboPriorite);

        this.add(panneauFormulaire, BorderLayout.CENTER);

        // Les boutons en bas
        JPanel panneauBoutons = new JPanel();
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnAnnuler = new JButton("Annuler");

        // Action pour annuler (ferme juste la fenêtre)
        btnAnnuler.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        // Action pour ajouter
        btnAjouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // On essaie de convertir le texte du lot en nombre entier
                    int lot = Integer.parseInt(champLot.getText());
                    // On récupère la priorité choisie
                    Priorite priorite = (Priorite) comboPriorite.getSelectedItem();

                    // On lance notre méthode d'ajout métier
                    ajouterLivraison(lot, priorite);

                    // Si tout s'est bien passé, on ferme la fenêtre
                    dispose();
                } catch (NumberFormatException ex) {
                    // Si l'utilisateur a tapé "ABC" au lieu de "123", ça tombe ici
                    afficherErreur("Le numéro de lot doit être un nombre entier valide.");
                }
            }
        });

        panneauBoutons.add(btnAjouter);
        panneauBoutons.add(btnAnnuler);
        this.add(panneauBoutons, BorderLayout.SOUTH);

        // Ajuste la taille de la fenêtre pour que tout rentre parfaitement
        this.pack();
        this.setResizable(false); // Empêche de redimensionner cette petite fenêtre
    }

    /**
     * Affiche une boite de dialogue pour les erreurs de saisies.
     */
    private void afficherErreur(String msg) {
        String[] erreurOptions = {"Oups..."};
        JOptionPane.showOptionDialog(this.miniServerUI, msg,
                "Erreur", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, erreurOptions, erreurOptions[0]);
    }

    /**
     * Ajoute une livraison à la liste des livraisons à effectuer (mise à jour du modèle)
     */
    private void ajouterLivraison(int lot, Priorite priorite) {
        // On crée le nouvel objet
        Livraison nouvelleLivraison = new Livraison(priorite, lot);

        // On s'assure qu'elle est bien définie E attente au démarrage
        nouvelleLivraison.setStatut(Statut.EN_ATTENTE);

        // On l'ajoute officiellement à la file du gestionnaire
        this.gestionnaireLivraisons.getLivraisonsAEffectuer().ajouter(nouvelleLivraison);

        //  On déclenche la mise à jour de l'interface
        this.gestionnaireLivraisons.notifierObservateurs();
    }
}