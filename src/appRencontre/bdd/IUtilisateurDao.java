package appRencontre.bdd;

import java.util.List;

import appRencontre.model.Utilisateur;

public interface IUtilisateurDao {

	public List<Utilisateur> getAllUtilisateur();

	public Utilisateur getUtilisateurByPseudo(String pseudo);

	public void ajouterUtilisateur(Utilisateur u);

	public void ajouterLike(Utilisateur qui, Utilisateur aQui);

	public List<String> getMatchs(String pseudo);
}
