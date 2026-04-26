# FormulaireLab – LAB 3
Application Android permettant de collecter des informations utilisateur via un formulaire moderne puis d’afficher un récapitulatif sur un second écran.

## Objectif:
Le but de ce laboratoire est de :
- Créer une interface de saisie utilisateur (formulaire)
- Naviguer entre deux activités avec un Intent explicite
- Transmettre des données avec putExtra() / getStringExtra()
- Implémenter des validations (email, champs obligatoires)
    
## Description de l’application:
L’application contient :
- Un écran Formulaire (saisie des informations)
- Un écran Récapitulatif (affichage des données)
- Données collectées :
    - Nom complet
    - Email
    - Téléphone
    - Adresse
    - Ville (via liste déroulante)
  
## Fonctionnalités:
- Saisie utilisateur avec champs stylisés
- Sélection de la ville via Spinner (liste des villes marocaines)
- Validation des données :
    - Champs obligatoires
    - Format email vérifié
- Navigation entre écrans avec Intent
- Affichage formaté du récapitulatif
- Bouton retour avec finish()
- Réinitialisation automatique du formulaire après retour

## Technologies utilisées:
- Android Studio
- Java
- XML (interface utilisateur)
- API minimum : 24 (Android 7.0)

## Aperçu de l’application:

<p align="center">
  <img width="244" src="https://github.com/user-attachments/assets/3064cc6c-a4d4-4dbf-a01c-9b02870e6083" />
  <img width="244" src="https://github.com/user-attachments/assets/35bca2dc-27c7-4e23-a3f4-d4ff3b338514" />
</p>

<p align="center">
  <img width="244" src="https://github.com/user-attachments/assets/74a00e98-dd5f-4ddc-9f83-9ab820a57888" />
  <img width="244" src="https://github.com/user-attachments/assets/095810d6-6a6a-445b-ae37-dcac1d2ec44b" />
  <img width="244" src="https://github.com/user-attachments/assets/48701e02-6606-4db4-9aaf-93c5d03cc631" />
</p>

## Structure du projet:

### **res/layout/activity_main.xml** – Formulaire

Ce fichier contient l’interface principale de saisie.

- Structure :
   - ScrollView (support petits écrans)
   - Carte centrale (design moderne avec ombre)
     
- Contenu:
   - Champs EditText personnalisés
   - Spinner pour les villes
   - Bouton stylisé (gradient bleu)
     
- Conteneur dynamique:
   - Fond dégradé
   - Inputs arrondis
   - Interface centrée et épurée

### **res/layout/activity_screen2.xml** – Récapitulatif

- Contenu:
  - Titre “Récapitulatif”
  - TextView affichant toutes les données
  - Bouton retour

- Fonction:
  - Affiche les informations envoyées depuis le formulaire
  - Interface sous forme de carte moderne
 

 ### **res/drawable/** – Design personnalisé
 Les fichiers drawable définissent l’apparence graphique de l’application.
 
- **bg_screen_gradient.xml**:
  
      --  Fond global avec gradient doux (rose → bleu → vert)
  
- **bg_card.xml**:
  
      -- Carte blanche avec coins arrondis + ombre
  
- **bg_button_left.xml**:
  
      -- Bouton orange (navigation accueil)
  
- **bg_input.xml**:
  
      -- Champs de saisie stylisés (fond clair + bordure)
  
- **bg_button_gradient.xml**:
  
      -- Bouton avec gradient bleu moderne
  
### **res/values/** – Ressources globales

- **colors.xml**:
  
      -- Palette de couleurs moderne
      -- Couleurs pastel + accents bleus
  
- **themes.xml / themes-night.xml**:
  
      -- Définit le thème global de l’application

### **java/ma/ens/Formulaire/MainActivity.java** – Formulaire

- **Rôle**:
  
      -- Gère la saisie utilisateur
  
- **Fonctionnalités**:
  
      -- Récupération des données des champs
      -- Validation (email + champs vides)
      -- Création d’un Intent

- **Navigation**:
  
      -- startActivity() → ouvre RecapActivity
      -- putExtra() → envoie les données
  
- **Bonus**:
  
      -- Réinitialisation des champs dans onResume()
  
### **java/ma/ens/Formulaire/RecapActivity.java**

- **Rôle**:
  
      -- Affiche les données reçues
  
- **Fonctionnalités**:
  
      -- getIntent() → récupère les données
      -- Affichage formaté avec emojis
      -- Gestion des valeurs vides
  
- **Navigation**:
  
      -- finish() → retour au formulaire



## Conclusion:
Ce laboratoire permet de maîtriser les bases fondamentales du développement Android :
   - Interaction utilisateur (formulaire)
   - Navigation entre écrans
   - Transmission de données
   - Validation et UX
     
Il constitue une étape essentielle avant des concepts plus avancés comme :
   - Fragments
   - API REST
   - Stockage local



