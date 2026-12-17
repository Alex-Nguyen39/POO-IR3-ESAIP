package appRencontre;
import java.util.Date;

public class AppMain {

	public static void main(String[] args) {
		Utilisateur u1 = new Utilisateur("U1", 23, "Marseille");
		Utilisateur u2 = new Utilisateur("U2", 22, "Paris");
		Utilisateur u3 = new Utilisateur("U3", 25, "Lyon");
		
		u1.liker(u2);
		u2.liker(u1);
		
		u1.liker(u3);

		u1.afficherMatchs();
		u3.afficherMatchs();
		
		Date aujourdhui = new Date();
		
		u1.envoieMessage(u2, "Salut U2 !", aujourdhui);
		u2.envoieMessage(u1, "Salut U1, ca va ?", aujourdhui);
		u1.envoieMessage(u2, "Oui et toi ?", aujourdhui);

		u1.envoieMessage(u3, "Coucou U3", aujourdhui);

		u1.afficherConversation(u2);
		u2.afficherConversation(u1);
		u1.afficherConversation(u3);
		
	}
}
