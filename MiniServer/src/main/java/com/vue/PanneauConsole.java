package com.vue;

import com.gestionnaireLivraisons.GestionnaireLivraisons;
import com.observer.Observable;
import com.observer.Observateur;

import javax.swing.*;
import java.awt.*;

/**
 * La classe qui constitue la console dans l'interface graphique.
 * On ajoute "implements Observateur" pour écouter les messages du serveur.
 */
public class PanneauConsole extends JPanel implements Observateur {

    private JTextArea console;
    private GestionnaireLivraisons gestionnaireLivraisons;

    /**
     * Constructeur pour cette classe.
     *
     * @param gestionnaireLivraisons Le gestionnaire de livraisons associé.
     */
    public PanneauConsole(GestionnaireLivraisons gestionnaireLivraisons) {
        this.gestionnaireLivraisons = gestionnaireLivraisons;

        // Mise en page du panneau
        this.setLayout(new BorderLayout());

        // Création et configuration de la zone de texte
        this.console = new JTextArea();
        this.console.setEditable(false); // L'utilisateur ne peut pas taper dedans
        this.console.setBackground(Color.BLACK); // Fond noir
        this.console.setForeground(Color.GREEN); // Texte vert "Matrix"

        // On change un peu la police pou
        this.console.setFont(new Font("Consolas", Font.BOLD, 12));

        // Ajout du panneau de défilement
        JScrollPane scrollPane = new JScrollPane(this.console);
        this.add(scrollPane, BorderLayout.CENTER);

        // On s'inscrit pour recevoir les notifications
        this.gestionnaireLivraisons.ajouterObservateur(this);
    }



    /**
     * Cette méthode est appelée quand le GestionnaireLivraisons notifie une nouvelle activité.
     */
    @Override
    public void seMettreAJour(Observable o) {
        // On récupère le dernier message d'activité du gestionnaire
        String nouveauMessage = this.gestionnaireLivraisons.consommerTrace();

        // On vérifie que le message n'est pas vide avant de l'afficher, importent
        if (nouveauMessage != null && !nouveauMessage.trim().isEmpty()) {
            this.console.append(nouveauMessage + "\n");

            // on force l'ascenseur à descendre tout en bas automatiquement
            this.console.setCaretPosition(this.console.getDocument().getLength());
        }
    }
}