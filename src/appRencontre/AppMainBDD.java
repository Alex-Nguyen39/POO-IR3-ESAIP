package appRencontre;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import appRencontre.bdd.MessageDao;
import appRencontre.bdd.UtilisateurDao;
import appRencontre.model.Message;
import appRencontre.model.Utilisateur;

public class AppMainBDD {

	public static void main(String[] args) {
		UtilisateurDao utilisateurDao = new UtilisateurDao();
		MessageDao messageDao = new MessageDao();
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");

		System.out.println("Utilisateurs dans la base :");
		List<Utilisateur> utilisateurs = utilisateurDao.getAllUtilisateur();
		for (Utilisateur u : utilisateurs) {
			System.out.println(u.getPseudo() + ", " + u.getAge() + " ans, " + u.getVille() + ", verifie : "
					+ u.verification() + ", interets : " + u.getCentreInterets());
		}

		Utilisateur u4 = utilisateurDao.getUtilisateurByPseudo("U4");
		if (u4 == null) {
			u4 = new Utilisateur("U4", 24, "Nice");
			u4.ajouterCentreInteret("Cinema");
			utilisateurDao.ajouterUtilisateur(u4);
			System.out.println("\nU4 ajoute dans la base.");
		} else {
			System.out.println("\nU4 existe deja dans la base.");
		}

		Utilisateur u1 = utilisateurDao.getUtilisateurByPseudo("U1");
		Utilisateur u2 = utilisateurDao.getUtilisateurByPseudo("U2");

		u1.liker(u4);
		u4.liker(u1);
		if (!utilisateurDao.getMatchs("U1").contains("U4")) {
			utilisateurDao.ajouterLike(u1, u4);
			utilisateurDao.ajouterLike(u4, u1);
		}
		System.out.println("Matchs de U1 dans la base : " + utilisateurDao.getMatchs("U1"));

		int nbAvant = u1.getMessages().size();
		u1.envoieMessage(u4, "Salut U4 !", new Date());
		if (u1.getMessages().size() > nbAvant) {
			messageDao.ajouterMessage(u1.getMessages().get(nbAvant));
		}

		System.out.println("\n--- Conversation U1 / U2 (base) ---");
		for (Message m : messageDao.getConversation(u1, u2)) {
			System.out.println(format.format(m.getDate()) + "  " + m.getExpediteur().getPseudo() + " : " + m.getTexte());
		}
		System.out.println("\n--- Conversation U1 / U4 (base) ---");
		for (Message m : messageDao.getConversation(u1, u4)) {
			System.out.println(format.format(m.getDate()) + "  " + m.getExpediteur().getPseudo() + " : " + m.getTexte());
		}
	}
}
