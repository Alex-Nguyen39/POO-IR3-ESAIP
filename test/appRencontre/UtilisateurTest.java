package appRencontre;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import appRencontre.model.Utilisateur;

class UtilisateurTest {
	
	private Utilisateur u1;
	private Utilisateur u2;
	
	@BeforeEach
	void setUp() {
		u1 = new Utilisateur("U1", 23, "Marseille");
		u2 = new Utilisateur("U2", 22, "Paris");
	}
	
	@Test
	void testEstMatchAvec() {
		u1.liker(u2);
		u2.liker(u1);
				
		assertTrue(u1.estMatchAvec(u2));
	}
	
	@Test
	void testEstMatchAvec2() {		
		u1.liker(u2);
		
		assertFalse(u1.estMatchAvec(u2));
	}

	@Test
	void testALike() {
		u1.liker(u2);
		
		assertTrue(u1.aDejaLike(u2));
	}
	
	@Test
	void testAPasLike() {		
		assertFalse(u1.aDejaLike(u2));
	}

}
