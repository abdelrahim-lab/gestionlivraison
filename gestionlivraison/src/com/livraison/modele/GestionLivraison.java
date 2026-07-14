package com.livraison.modele;

 import java.awt.*;
import java.awt.event.*;

public class GestionLivraison extends Frame implements ActionListener {


	    Label lNom, lAdresse, lTel, lColis, lStatutAvant, lStatutApres;
	    TextField txtNom, txtAdresse, txtTel, txtColis;
	    Choice statutAvant, statutApres;
	    Button btnEnregistrer, btnEffacer;

	    public GestionLivraison() {

	        setTitle("Gestion de Livraison");
	        setSize(800, 500); // fenêtre plus grande
	        setLayout(null);

	        // Couleur de fond
	        setBackground(new Color(220, 240, 255));

	        // Labels
	        lNom = new Label("Nom du client :");
	        lAdresse = new Label("Adresse :");
	        lTel = new Label("Téléphone :");
	        lColis = new Label("Nom du colis :");
	        lStatutAvant = new Label("Statut avant livraison :");
	        lStatutApres = new Label("Statut après livraison :");

	        // Champs de saisie
	        txtNom = new TextField();
	        txtAdresse = new TextField();
	        txtTel = new TextField();
	        txtColis = new TextField();

	        // Listes déroulantes
	        statutAvant = new Choice();
	        statutAvant.add("En attente");
	        statutAvant.add("Préparation");
	        statutAvant.add("En cours");

	        statutApres = new Choice();
	        statutApres.add("Livré");
	        statutApres.add("Non livré");
	        statutApres.add("Retourné");

	        // Boutons
	        btnEnregistrer = new Button("Enregistrer");
	        btnEffacer = new Button("Effacer");

	        // Positionnement
	        lNom.setBounds(80, 70, 150, 30);
	        txtNom.setBounds(250, 70, 250, 30);

	        lAdresse.setBounds(80, 120, 150, 30);
	        txtAdresse.setBounds(250, 120, 250, 30);

	        lTel.setBounds(80, 170, 150, 30);
	        txtTel.setBounds(250, 170, 250, 30);

	        lColis.setBounds(80, 220, 150, 30);
	        txtColis.setBounds(250, 220, 250, 30);

	        lStatutAvant.setBounds(80, 270, 150, 30);
	        statutAvant.setBounds(250, 270, 250, 30);

	        lStatutApres.setBounds(80, 320, 150, 30);
	        statutApres.setBounds(250, 320, 250, 30);

	        btnEnregistrer.setBounds(200, 390, 120, 40);
	        btnEffacer.setBounds(380, 390, 120, 40);

	        // Couleurs des boutons
	        btnEnregistrer.setBackground(Color.GREEN);
	        btnEffacer.setBackground(Color.RED);

	        // Ajout des composants
	        add(lNom);
	        add(txtNom);
	        add(lAdresse);
	        add(txtAdresse);
	        add(lTel);
	        add(txtTel);
	        add(lColis);
	        add(txtColis);
	        add(lStatutAvant);
	        add(statutAvant);
	        add(lStatutApres);
	        add(statutApres);
	        add(btnEnregistrer);
	        add(btnEffacer);

	        // Événements
	        btnEnregistrer.addActionListener(this);
	        btnEffacer.addActionListener(this);

	        addWindowListener(new WindowAdapter() {
	            public void windowClosing(WindowEvent e) {
	                dispose();
	            }
	        });

	        setVisible(true);
	    }

	    public void actionPerformed(ActionEvent e) {

	        if (e.getSource() == btnEnregistrer) {
	            System.out.println("Client : " + txtNom.getText());
	            System.out.println("Adresse : " + txtAdresse.getText());
	            System.out.println("Téléphone : " + txtTel.getText());
	            System.out.println("Colis : " + txtColis.getText());
	            System.out.println("Avant : " + statutAvant.getSelectedItem());
	            System.out.println("Après : " + statutApres.getSelectedItem());
	        }

	        if (e.getSource() == btnEffacer) {
	            txtNom.setText("");
	            txtAdresse.setText("");
	            txtTel.setText("");
	            txtColis.setText("");
	        }
	    }

	    public static void main(String[] args) {
	        new GestionLivraison();
	    }
	
       
    }



