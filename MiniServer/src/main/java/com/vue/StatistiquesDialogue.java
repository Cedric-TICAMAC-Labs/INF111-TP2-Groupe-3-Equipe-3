package com.vue;

import com.gestionnaireLivraisons.GestionnaireLivraisons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * La classe des boites de dialogues pour l'affichage des statistiques.
 */
public class StatistiquesDialogue extends JDialog {

    final private GestionnaireLivraisons gestionnaireLivraisons;
    private JPanel infos;   // regroupe les informations

    /**
     * Le constructeur pour une boite de dialogue de statistiques.
     */
    public StatistiquesDialogue(MiniServerUI miniServerUI, GestionnaireLivraisons gestionnaireLivraisons) {
        super(miniServerUI, "Statistiques", true);
        this.gestionnaireLivraisons = gestionnaireLivraisons;

        this.initialiserComposants();

        // On ajuste la taille automatiquement en fonction du texte,
        // et on empêche le redimensionnement pour que ça reste propre.
        this.pack();
        this.setResizable(false);
    }

    /**
     * Prépare la boite de dialogue pour les statistiques
     */
    private void initialiserComposants() {
        this.setLayout(new BorderLayout(10, 10));

        // Le panneau central avec les informations
        this.infos = new JPanel(new GridLayout(0, 1, 5, 10));
        this.infos.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30)); // Marges généreuses

        // Récupération des données depuis le gestionnaire
        int nbLivreursEnregistres = this.gestionnaireLivraisons.getLivreursEnregistres().taille();
        int nbLivreursAuthentifies = this.gestionnaireLivraisons.getLivreursAuthentifies().size();
        int nbLivraisonsAEffectuer = this.gestionnaireLivraisons.getLivraisonsAEffectuer().taille();
        int nbLivraisonsEchouees = this.gestionnaireLivraisons.getLivraisonsEchouees().taille();

        // Création des étiquettes avec une police un peu plus grande pour la lisibilité
        Font policeStats = new Font("Arial", Font.PLAIN, 14);

        JLabel lblEnregistres = new JLabel("Livreurs enregistrés : " + nbLivreursEnregistres);
        lblEnregistres.setFont(policeStats);

        JLabel lblAuthentifies = new JLabel("Livreurs authentifiés : " + nbLivreursAuthentifies);
        lblAuthentifies.setFont(policeStats);

        JLabel lblAttente = new JLabel("Livraisons à effectuer : " + nbLivraisonsAEffectuer);
        lblAttente.setFont(policeStats);

        JLabel lblEchouees = new JLabel("Livraisons échouées : " + nbLivraisonsEchouees);
        lblEchouees.setFont(policeStats);
        // On met les échecs en rouge, c'est un petit détail visuel toujours apprécié !
        lblEchouees.setForeground(new Color(200, 0, 0));

        // Ajout des étiquettes au panneau central
        this.infos.add(lblEnregistres);
        this.infos.add(lblAuthentifies);
        this.infos.add(new JSeparator()); // Petite ligne de séparation visuelle
        this.infos.add(lblAttente);
        this.infos.add(lblEchouees);

        this.add(this.infos, BorderLayout.CENTER);

        // 2. Le panneau du bas avec le bouton "Fermer"
        JPanel panneauBas = new JPanel();
        JButton btnFermer = new JButton("Fermer");

        btnFermer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // quit la boîte de dialogue
            }
        });

        panneauBas.add(btnFermer);
        this.add(panneauBas, BorderLayout.SOUTH);
    }
}