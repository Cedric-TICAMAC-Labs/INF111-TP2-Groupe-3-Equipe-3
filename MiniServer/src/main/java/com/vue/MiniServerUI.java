package com.vue;

import com.atoudeft.serveur.Serveur;
import com.gestionnaireLivraisons.GestionnaireLivraisons;
import com.controleur.EcouteurMenuApplication;
import com.controleur.EcouteurListeLivreurs;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * La classe principale de l'interface utilisateur de l'application MiniServer
 */
public class MiniServerUI extends JFrame {
    final private Serveur serveur;
    final private GestionnaireLivraisons gestionnaireLivraisons;

    /**
     * Constructeur pour l'interface graphique
     */
    public MiniServerUI(Serveur serveur, GestionnaireLivraisons gestionnaireLivraisons) {
        this.serveur = serveur;
        this.gestionnaireLivraisons = gestionnaireLivraisons;
        this.initialiserComposants();
        this.configurerFenetrePrincipale();
    }

    /**
     * Getter pour le gestionnaire de livraisons.
     */
    public GestionnaireLivraisons getGestionnaireLivraisons() {
        return gestionnaireLivraisons;
    }

    /**
     * Configure la fenêtre graphique.
     */
    private void configurerFenetrePrincipale() {
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // On bloque la fermeture brutale
        this.setTitle("Gestionnaire de livraisons");
        this.setSize(980, 550); // J'ai augmenté un peu la hauteur pour bien voir la console
        this.setLocation(100, 100);
    }

    /**
     * Création et placement des composants de la fenêtre principale
     */
    private void initialiserComposants() {
        // ==========================================
        // 1. LE MENU (JMenuBar)
        // ==========================================
        JMenuBar menuBar = new JMenuBar();
        JMenu menuApp = new JMenu("Application");

        JMenuItem itemAjouter = new JMenuItem("Ajouter Livraison");
        JMenuItem itemStat = new JMenuItem("Statistiques");
        JMenuItem itemQuitter = new JMenuItem("Quitter");

        // On assigne des "mots de passe" (ActionCommand) pour que l'écouteur sache sur quoi on a cliqué
        itemAjouter.setActionCommand("AJOUTER");
        itemStat.setActionCommand("STATS");

        // L'écouteur principal pour le menu (qui sera codé à la prochaine question)
        EcouteurMenuApplication ecouteurMenu = new EcouteurMenuApplication(this);
        itemAjouter.addActionListener(ecouteurMenu);
        itemStat.addActionListener(ecouteurMenu);

        // L'écouteur anonyme exigé par le prof pour le bouton Quitter
        itemQuitter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quitter();
            }
        });

        // On assemble le menu
        menuApp.add(itemAjouter);
        menuApp.add(itemStat);
        menuApp.addSeparator(); // Petite ligne esthétique
        menuApp.add(itemQuitter);
        menuBar.add(menuApp);

        // On attache la barre de menu à la fenêtre
        this.setJMenuBar(menuBar);

        // ==========================================
        // 2. LE CONTENU DE LA FENÊTRE (Les 3 panneaux)
        // ==========================================
        Container contentPane = this.getContentPane();
        contentPane.setLayout(new BorderLayout(5, 5)); // 5 pixels d'espacement

        // On instancie nos 3 super panneaux !
        PanneauLivreurs pLivreurs = new PanneauLivreurs(this, this.gestionnaireLivraisons);
        PanneauLivraisons pLivraisons = new PanneauLivraisons(this.gestionnaireLivraisons);
        PanneauConsole pConsole = new PanneauConsole(this.gestionnaireLivraisons);

        // On n'oublie pas de brancher notre écouteur de double-clic sur le panneau des livreurs !
        EcouteurListeLivreurs ecouteurLL = new EcouteurListeLivreurs(pLivreurs);
        pLivreurs.enregisterEcouteur(ecouteurLL);

        // Pour mettre Livreurs à gauche et Livraisons à droite, on utilise un GridLayout(1 ligne, 2 colonnes)
        JPanel panneauCentre = new JPanel(new GridLayout(1, 2, 5, 0));
        panneauCentre.add(pLivreurs);
        panneauCentre.add(pLivraisons);

        // On fixe un peu la taille de la console en bas
        pConsole.setPreferredSize(new Dimension(this.getWidth(), 150));

        // On place tout ça dans la maison
        contentPane.add(panneauCentre, BorderLayout.CENTER);
        contentPane.add(pConsole, BorderLayout.SOUTH);

        // ==========================================
        // 3. L'ÉCOUTEUR DE FERMETURE DE FENÊTRE
        // ==========================================
        // Si l'utilisateur clique sur la croix "X" de la fenêtre, on intercepte et on lance quitter()
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                quitter();
            }
        });
    }

    /**
     * Quitter l'application : sauvegarde et fermeture.
     */
    public void quitter() {
        this.serveur.arreter();
        this.gestionnaireLivraisons.quitter();
        this.dispose();
        System.exit(0);
    }
}