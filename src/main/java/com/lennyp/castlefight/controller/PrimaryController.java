package com.lennyp.castlefight.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.image.Image;

public class PrimaryController {

    @FXML
    private ImageView ElfeImageView;

    @FXML
    private ImageView NainImageView;

    @FXML
    private ImageView GuerrierImageView;

    @FXML
    private ImageView SorciereImageView;

    @FXML
    private ImageView Perso1;

    @FXML
    private ImageView Perso2;

    @FXML
    private Button quitterbutton;

    @FXML
    private String Elfe = ("/image/Elfe.jpg");

    @FXML
    private String Guerrier = ("/image/Guerrier.jpg");

    @FXML
    private String Nain = ("/image/nain.jpg");

    @FXML
    private String Sorciere = ("/image/Sorciere.jpg");

    private int pos = 1;
    private int Joueurselect;

    @FXML
    protected void quitAction(ActionEvent e) {
        Platform.exit();
    }

 protected void selectPersoAction (MouseEvent evenement) {        
        ImageView imageCliquee = (ImageView) evenement.getSource();
        String fxIdClique = imageCliquee.getId();
        
        // Ta logique de récupération du nom de fichier est bonne
        String nomFichier = ""; // Initialise à vide pour éviter les erreurs
        if (fxIdClique.equals("ElfeImageView")) {
            nomFichier = "Elfe.jpg"; 
        } else if (fxIdClique.equals("NainImageView")) {
            nomFichier = "nain.jpg"; // Attention à la casse "nain.jpg" vs "Nain.jpg" (vérifie ton fichier !)
        } else if (fxIdClique.equals("GuerrierImageView")) {
            nomFichier = "Guerrier.jpg";
        } else if (fxIdClique.equals("SorciereImageView")) {
            nomFichier = "Sorciere.jpg";
        } else {
            return;
        }

        // Chargement de l'image
        // Attention : Si l'image ne s'affiche pas, vérifie que le dossier s'appelle bien "image" au singulier dans resources
        Image imagePersonnage = new Image(getClass().getResourceAsStream("/image/" + nomFichier));

        // 2. SUPPRIME LA LIGNE "int Joueurselect = 0;" D'ICI

        // La logique corrigée
        if (Joueurselect == 1) {
            Perso1.setImage(imagePersonnage);
            Joueurselect = 2; // On passe la main au joueur 2
            System.out.println("Joueur 1 a choisi : " + nomFichier); // Debug pour voir si ça marche
        }
        else if (Joueurselect == 2) {
            Perso2.setImage(imagePersonnage);
            Joueurselect = 1; // On repasse au joueur 1
            System.out.println("Joueur 2 a choisi : " + nomFichier);
        }
    }
}


