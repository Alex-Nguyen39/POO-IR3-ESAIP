package appRencontre;

import java.util.Date;

public class Message {
	private Utilisateur expediteur;
	private Utilisateur destinateur;
	private String texte;
	private Date date;

	public Message(Utilisateur exp, Utilisateur dest, String texte, Date date) {
		this.expediteur = exp;
		this.destinateur = dest;
		this.texte = texte;
		this.date = date;
	}
	
	//Getters 
	public Utilisateur getExpediteur() {
		return expediteur;
	}

	public Utilisateur getDestinateur() {
		return destinateur;
	}

	public String getTexte() {
		return texte;
	}

	public Date getDate() {
		return date;
	}
	
}
