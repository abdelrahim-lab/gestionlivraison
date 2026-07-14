package com.livraison.modele;

public class Client extends Personne {
	private String codeClient;
	
	public Client(String nom,String prenom,String telephone,String codeClient) {
		super(nom,prenom,telephone);
		this.codeClient=codeClient;
	}
	
	public String getCodeClient() {
		return codeClient;
	}

}
