package appRencontre.bdd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import appRencontre.model.Message;
import appRencontre.model.Utilisateur;
import appRencontre.util.MyConnection;

public class MessageDao implements IMessageDao {

	@Override
	public void ajouterMessage(Message m) {
		String query = "INSERT INTO message (expediteur, destinataire, texte, date_envoi) VALUES (?, ?, ?, ?)";

		try {
			Connection conn = MyConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, m.getExpediteur().getPseudo());
			ps.setString(2, m.getDestinateur().getPseudo());
			ps.setString(3, m.getTexte());
			ps.setTimestamp(4, new Timestamp(m.getDate().getTime()));
			ps.executeUpdate();
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Message> getConversation(Utilisateur a, Utilisateur b) {
		String query = """
				SELECT expediteur, texte, date_envoi
				FROM message
				WHERE (expediteur = ? AND destinataire = ?)
				   OR (expediteur = ? AND destinataire = ?)
				ORDER BY date_envoi, id""";
		List<Message> conversation = new ArrayList<Message>();

		try {
			Connection conn = MyConnection.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, a.getPseudo());
			ps.setString(2, b.getPseudo());
			ps.setString(3, b.getPseudo());
			ps.setString(4, a.getPseudo());
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Date date = new Date(rs.getTimestamp("date_envoi").getTime());
				Message m;
				if (rs.getString("expediteur").equals(a.getPseudo())) {
					m = new Message(a, b, rs.getString("texte"), date);
				} else {
					m = new Message(b, a, rs.getString("texte"), date);
				}
				conversation.add(m);
			}
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return conversation;
	}

}
