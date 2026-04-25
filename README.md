<p align="center">
  <img src="https://upload.wikimedia.org/wikipedia/commons/2/2a/Ets_quebec_logo.png" alt="Logo ÉTS" width="300">
</p>

# INF111 - Projet : Application de Gestion des Livraisons
## Travail Pratique 2 : Réalisation de l'interface utilisateur

**Département des enseignements généraux | École de technologie supérieure (ÉTS)**

---

## 👥 Membres de l'équipe (Groupe 03 - Équipe 03)
* **Cédric Arnold Djague Nguefack**
* **Dar Stevycart Desvarieux**
* **Cyrille Thierry Tchuindjang Nkameni**

## 📋 Présentation du projet
Ce projet consiste en la réalisation d'une application client-serveur complète pour la gestion logistique d'une entreprise de livraison. Ce deuxième travail pratique (TP2) se concentre sur l'implémentation d'une interface utilisateur riche (GUI) pour le module **MiniServer** en utilisant la librairie **Java Swing**.

## 🛠️ Architecture Logicielle
L'application repose sur des principes fondamentaux de programmation orientée objet :
* **Architecture MVC (Modèle-Vue-Contrôleur)** : Séparation entre la logique métier (Modèle), les composants graphiques (Vue) et la gestion des événements (Contrôleur).
* **Patron de conception Observer** : Mise à jour automatique de l'interface utilisateur lors de changements dans le modèle (nouvelles connexions, mises à jour de statuts).
* **Communication Réseau Multithreadée** : Traitement des requêtes via des Sockets TCP sans bloquer l'interface graphique.

---

## 🚀 Instructions d'exécution
1. **Importation** : Importer le dossier racine dans IntelliJ IDEA.
2. **Configuration Maven** : Si une notification "Maven build scripts found" apparaît, cliquez sur **Load**.
3. **Lancement** : Exécuter `com.demo.MainApp` (Serveur) puis `com.demo.Main` (Client).

---

## ⚠️ Dépannage : "ERREUR dans la lecture du fichier de livreurs"
Si le programme ne trouve pas le fichier `livreurs.txt` au démarrage ou à la fermeture, voici les solutions correctives :

### Solution 1 : Ajuster la Configuration (Sans modifier le code)
1. Allez dans **Run > Edit Configurations...**
2. Sélectionnez **MainApp**.
3. Modifiez le **Working directory** pour qu'il pointe vers le dossier `/MiniServer` (et non la racine du dépôt).

### Solution 2 : Modifier les chemins dans le code (Solution permanente)
Si l'erreur persiste, modifiez les deux fichiers suivants pour forcer le chemin relatif au module :

**1. Dans `Config.java` :**
```java
// Remplacer la ligne existante par :
public static String fichierLivreurs = "MiniServer/src/main/livreurs.txt";
