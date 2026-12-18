package appRencontre;
import java.util.Date;

import appRencontre.model.Message;
import appRencontre.model.Utilisateur;

public class AppMain {

	public static void main(String[] args) {
		Utilisateur u1 = new Utilisateur("U1", 23, "Marseille");
		Utilisateur u2 = new Utilisateur("U2", 22, "Paris");
		Utilisateur u3 = new Utilisateur("U3", 25, "Lyon");
		
		u1.liker(u2);
		u2.liker(u1);
		
		u1.liker(u3);

		afficherMatchs(u1);
		afficherMatchs(u3);
		
		Date aujourdhui = new Date();
		
		u1.envoieMessage(u2, "Salut U2 !", aujourdhui);
		u2.envoieMessage(u1, "Salut U1, ca va ?", aujourdhui);
		u1.envoieMessage(u2, "Oui et toi ?", aujourdhui);

		u1.envoieMessage(u3, "Coucou U3", aujourdhui);

		afficherConversation(u1, u2);
		afficherConversation(u2, u1);
		afficherConversation(u1, u3);
		
	}
	
	public static void afficherMatchs(Utilisateur utilisateur) {
		System.out.println("Matchs de " + utilisateur.getPseudo()+ " :");
		int compteur = 0;
		for (Utilisateur u : utilisateur.getUtilisateursMatches()) {
			System.out.println("  - " + u.getPseudo());
			compteur++;
		}
		if (compteur == 0) {
			System.out.println("  aucun match pour le moment");
		}
	}

	public static void afficherConversation(Utilisateur utilisateur, Utilisateur autre) {
		System.out.println("\n--- Conversation entre " + utilisateur.getPseudo() + " et " + autre.getPseudo() + " ---");
		int compteur = 0;
		for (Message m : utilisateur.getMessages()) {
			if (m.getExpediteur() == autre || m.getDestinateur() == autre) {
				System.out.println(m.getExpediteur().getPseudo() + " : " + m.getTexte());
				compteur++;
			}
		}
		if (compteur == 0) {
			System.out.println("(aucun message)");
		}
	}
}
