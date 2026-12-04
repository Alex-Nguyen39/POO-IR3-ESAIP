package appRencontre;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;


public class Utilisateur {

	private String pseudo;
	private int age;
	private String ville;
	private List<String> centreInteret;
	private boolean estVerifie = false;
	private List<Utilisateur> likes;
	private List<Utilisateur> matchs;
	private List<Message> messages;
	
	
	
	public Message envoieMessage(Utilisateur dest, String texte, Date date) {
		if (!this.estMatchAvec(dest)) {
			System.out.println(this.pseudo + " ne peut pas ecrire a " + dest.getPseudo() + " : pas de match !");
			return null;
		}
		return new Message(this, dest, texte, date);
	}
	public Utilisateur(String pseudo, int age, String ville) {
		this.pseudo = pseudo;
		this.age = age;
		this.ville = ville;
		this.centreInteret = new ArrayList<String>();
		this.likes = new ArrayList<Utilisateur>();
		this.matchs = new ArrayList<Utilisateur>();
		this.messages = new ArrayList<Message>();
	}
	
	public void ajouterCentreInteret(String interet) {
		this.centreInteret.add(interet);
	}
	
	public void verifier() {
		this.estVerifie = true;
	}

	public boolean verification() {
		return estVerifie;
	}

	
	public void liker(Utilisateur u) {
		this.likes.add(u);
		if (u.aLike(this)) {
			this.matchs.add(u);
			u.matchs.add(this);
			
		}
	}
	
	public boolean aLike(Utilisateur u) {
		return this.likes.contains(u);
	}
	
	public boolean estMatchAvec(Utilisateur u) {
		return this.matchs.contains(u);
	}
	
	public void afficherMatchs() {
		System.out.println("Matchs de " + this.pseudo + " :");
		int compteur = 0;
		for (Utilisateur u : this.matchs) {
			System.out.println("  - " + u.getPseudo());
			compteur++;
		}
		if (compteur == 0) {
			System.out.println("  aucun match pour le moment");
		}
	}
	
	public void tchater(Utilisateur dest, String texte, Date date) {
		Message m = this.envoieMessage(dest, texte, date);
		if (m != null) {
			this.messages.add(m);
			dest.messages.add(m);
		}
	}
	
	public void afficherConversation(Utilisateur autre) {
		System.out.println("\n--- Conversation entre " + this.pseudo + " et " + autre.getPseudo() + " ---");
		int compteur = 0;
		for (Message m : this.messages) {
			if (m.getExpediteur() == autre || m.getDestinateur() == autre) {
				System.out.println(m.getExpediteur().getPseudo() + " : " + m.getTexte());
				compteur++;
			}
		}
		if (compteur == 0) {
			System.out.println("(aucun message)");
		}
	}


	// Getters

		public String getPseudo() {
			return pseudo;
		}

		public int getAge() {
			return age;
		}

		public String getVille() {
			return ville;
		}

		public List<String> getCentreInteret() {
			return centreInteret;
		}

		public List<Utilisateur> getLikes() {
			return likes;
		}
		public List<Utilisateur> getMatch() {
			return matchs;
		}

}
