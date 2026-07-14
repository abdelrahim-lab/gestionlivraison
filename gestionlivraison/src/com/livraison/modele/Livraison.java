package com.livraison.modele;

public class Livraison implements Livrable{
	private Client client;
	private Colis colis;
	private Adresse adresse;
	private String typeLivraison;
	private String statut;
	
	public Livraison(Client client,Colis colis,Adresse adresse,String typeLivraison) {
		this.client=client;
		this.colis=colis;
		this.adresse=adresse;
		this.typeLivraison=typeLivraison;
		this.statut="en cours";
	}
	public void affecterLivreur(Livreur livreur) {
	}
	public void marquercommeLivree() {
		this.statut="livree";
	}
@Override	
	public double calculerFrais() {
	double base=colis.getPoids()*500;
	if
	(typeLivraison.equalsIgnoreCase("express")) {
		return base+2000;
	}
	return base;
}
public void afficherinfo() {
	System.out.println("Client:"+client.getNom());
	System.out.println("Adresse:"+adresse);
	System.out.println("Statut:"+statut);
	System.out.println("Frais:"+calculerFrais()+"FCFA");
}


}
