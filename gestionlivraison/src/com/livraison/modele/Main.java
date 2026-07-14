package com.livraison.modele;

public class Main {

	public static void main(String[] args) {
		
		Client client = new Client("adamou","souley","90000","cl001");
		Livreur livreur = new Livreur("issa","abdou","86000","Lv001","Moto");
		Adresse adresse = new Adresse("Niamey","Yantala","Rue 12");
		Colis colis = new Colis("C001",4.5,"Ordinateur");
		
		Livraison livraison = new Livraison(client,colis,adresse,"express");
		livraison.affecterLivreur(livreur);
		
		livraison.afficherinfo();
		
		livraison.marquercommeLivree();
		System.out.println("Statut apres livraison: livree");

	}

}
