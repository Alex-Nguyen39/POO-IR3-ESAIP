package appRencontre.bdd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import appRencontre.model.Utilisateur;
import appRencontre.util.MyConnection;

public class UtilisateurDao implements IUtilisateurDao {

	@Override
	public List<Utilisateur> getAllUtilisateur() {
		String query = "SELECT pseudo, age, ville, est_verifie FROM utilisateur ORDER BY pseudo";
		List<Utilisateur> utilisateurs = new ArrayList<Utilisateur>();

		try {
			Connection conn = MyConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Utilisateur u = new Utilisateur(rs.getString("pseudo"), rs.getInt("age"), rs.getString("ville"));
				if (rs.getBoolean("est_verifie")) {
					u.verifier();
				}
				chargerCentresInteret(conn, u);
				utilisateurs.add(u);
			}
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return utilisateurs;
	}

	@Override
	public Utilisateur getUtilisateurByPseudo(String pseudo) {
		String query = "SELECT pseudo, age, ville, est_verifie FROM utilisateur WHERE pseudo = ?";
		Utilisateur u = null;

		try {
			Connection conn = MyConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, pseudo);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				u = new Utilisateur(rs.getString("pseudo"), rs.getInt("age"), rs.getString("ville"));
				if (rs.getBoolean("est_verifie")) {
					u.verifier();
				}
				chargerCentresInteret(conn, u);
			}
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return u;
	}

	@Override
	public void ajouterUtilisateur(Utilisateur u) {
		String query = "INSERT INTO utilisateur (pseudo, age, ville, est_verifie) VALUES (?, ?, ?, ?)";
		String queryInteret = "INSERT INTO centre_interet (pseudo, interet) VALUES (?, ?)";

		try {
			Connection conn = MyConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, u.getPseudo());
			ps.setInt(2, u.getAge());
			ps.setString(3, u.getVille());
			ps.setBoolean(4, u.verification());
			ps.executeUpdate();

			for (String interet : u.getCentreInterets()) {
				PreparedStatement ps2 = conn.prepareStatement(queryInteret);
				ps2.setString(1, u.getPseudo());
				ps2.setString(2, interet);
				ps2.executeUpdate();
			}
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void ajouterLike(Utilisateur qui, Utilisateur aQui) {
		String query = "INSERT INTO aime (pseudo, pseudo_aime) VALUES (?, ?)";

		try {
			Connection conn = MyConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, qui.getPseudo());
			ps.setString(2, aQui.getPseudo());
			ps.executeUpdate();
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<String> getMatchs(String pseudo) {
		String query = """
				SELECT a1.pseudo_aime AS pseudo_match
				FROM aime a1
				JOIN aime a2 ON a1.pseudo = a2.pseudo_aime AND a1.pseudo_aime = a2.pseudo
				WHERE a1.pseudo = ?""";
		List<String> matchs = new ArrayList<String>();

		try {
			Connection conn = MyConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, pseudo);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				matchs.add(rs.getString("pseudo_match"));
			}
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return matchs;
	}

	private void chargerCentresInteret(Connection conn, Utilisateur u) throws SQLException {
		String query = "SELECT interet FROM centre_interet WHERE pseudo = ? ORDER BY id";
		PreparedStatement ps = conn.prepareStatement(query);
		ps.setString(1, u.getPseudo());
		ResultSet rs = ps.executeQuery();

		while (rs.next()) {
			u.ajouterCentreInteret(rs.getString("interet"));
		}
	}

}
