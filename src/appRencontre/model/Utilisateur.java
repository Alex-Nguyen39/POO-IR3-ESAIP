package appRencontre.model;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Utilisateur {

	private String pseudo;
	private int age;
	private String ville;
	private List<String> centreInterets;
	private boolean estVerifie = false;
	private List<Utilisateur> utilisateursLikes;
	private List<Utilisateur> utilisateursMatches;
	private List<Message> messages;

	public Utilisateur(String pseudo, int age, String ville) {
		this.pseudo = pseudo;
		this.age = age;
		this.ville = ville;
		this.centreInterets = new ArrayList<String>();
		this.utilisateursLikes = new ArrayList<Utilisateur>();
		this.utilisateursMatches = new ArrayList<Utilisateur>();
		this.messages = new ArrayList<Message>();
	}

	public void envoieMessage(Utilisateur dest, String texte, Date date) {
		if (!this.estMatchAvec(dest)) {
			System.out.println(this.pseudo + " ne peut pas ecrire a " + dest.getPseudo() + " : pas de match !");
		} else {
			Message m = new Message(this, dest, texte, date);
			if (m != null) {
				this.messages.add(m);
				dest.messages.add(m);
			}
		}
	}
	
	public void ajouterCentreInteret(String interet) {
		this.centreInterets.add(interet);
	}

	public void verifier() {
		this.estVerifie = true;
	}

	public boolean verification() {
		return estVerifie;
	}

	public void liker(Utilisateur u) {
		this.utilisateursLikes.add(u);
		if (u.aDejaLike(this)) {
			this.utilisateursMatches.add(u);
			u.utilisateursMatches.add(this);

		}
	}

	public boolean aDejaLike(Utilisateur u) {
		return this.utilisateursLikes.contains(u);
	}

	public boolean estMatchAvec(Utilisateur u) {
		return this.utilisateursMatches.contains(u);
	}

	public List<Message> getMessages() {
		return messages;
	}

	public void setMessages(List<Message> messages) {
		this.messages = messages;
	}

	public String getPseudo() {
		return pseudo;
	}

	public int getAge() {
		return age;
	}

	public String getVille() {
		return ville;
	}

	public List<String> getCentreInterets() {
		return centreInterets;
	}

	public boolean isEstVerifie() {
		return estVerifie;
	}

	public void setEstVerifie(boolean estVerifie) {
		this.estVerifie = estVerifie;
	}

	public List<Utilisateur> getUtilisateursLikes() {
		return utilisateursLikes;
	}

	public void setUtilisateursLikes(List<Utilisateur> utilisateursLikes) {
		this.utilisateursLikes = utilisateursLikes;
	}

	public List<Utilisateur> getUtilisateursMatches() {
		return utilisateursMatches;
	}

	public void setUtilisateursMatches(List<Utilisateur> utilisateursMatches) {
		this.utilisateursMatches = utilisateursMatches;
	}

	public void setPseudo(String pseudo) {
		this.pseudo = pseudo;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setVille(String ville) {
		this.ville = ville;
	}

	public void setCentreInterets(List<String> centreInterets) {
		this.centreInterets = centreInterets;
	}

}
