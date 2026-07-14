package com.livraison.modele;

public class Livreur extends Personne {
	private String matricule;
	public Livreur(String nom,String prenom,String telephone,String matricule,String moyentransport) {
		super(nom,prenom,telephone);
		this.matricule=matricule;
	}
	public String getMatricule() {
		return matricule;
	}

}
