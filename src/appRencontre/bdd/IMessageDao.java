package appRencontre.bdd;

import java.util.List;

import appRencontre.model.Message;
import appRencontre.model.Utilisateur;

public interface IMessageDao {

	public void ajouterMessage(Message m);

	public List<Message> getConversation(Utilisateur a, Utilisateur b);
}
