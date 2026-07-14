package com.livraison.modele;

public class Adresse {
	private String ville;
	private String quartier;
	private String rue;
	
	public Adresse(String ville,String quartier,String rue) {
		this.ville=ville;
		this.quartier=quartier;
		this.rue=rue;
	}
	@Override
	public String toString() {
		return ville+","+quartier+","+rue;
	}
	
	}


