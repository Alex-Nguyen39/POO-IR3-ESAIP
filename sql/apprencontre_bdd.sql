-- =========================================================
--  Base de donnees AppRencontre
--  A executer dans phpMyAdmin (onglet SQL) ou dans MySQL
-- =========================================================

DROP DATABASE IF EXISTS apprencontre_bdd;
CREATE DATABASE apprencontre_bdd CHARACTER SET utf8mb4;
USE apprencontre_bdd;

-- ---------------------------------------------------------
-- Table utilisateur  (classe Utilisateur)
-- le pseudo sert de cle primaire : 2 utilisateurs ne peuvent
-- pas avoir le meme pseudo
-- ---------------------------------------------------------
CREATE TABLE utilisateur (
    pseudo       VARCHAR(50) PRIMARY KEY,
    age          INT         NOT NULL,
    ville        VARCHAR(50) NOT NULL,
    est_verifie  BOOLEAN     NOT NULL DEFAULT FALSE
);

-- ---------------------------------------------------------
-- Table centre_interet  (attribut List<String> centreInteret)
-- un utilisateur peut avoir plusieurs centres d'interet
-- ---------------------------------------------------------
CREATE TABLE centre_interet (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    pseudo   VARCHAR(50) NOT NULL,
    interet  VARCHAR(50) NOT NULL,
    FOREIGN KEY (pseudo) REFERENCES utilisateur(pseudo) ON DELETE CASCADE
);

-- ---------------------------------------------------------
-- Table aime  (attribut List<Utilisateur> likes)
-- une ligne = "pseudo" a like "pseudo_aime"
-- un match = 2 lignes dans les 2 sens (U1 -> U2 et U2 -> U1)
-- ---------------------------------------------------------
CREATE TABLE aime (
    pseudo       VARCHAR(50) NOT NULL,
    pseudo_aime  VARCHAR(50) NOT NULL,
    PRIMARY KEY (pseudo, pseudo_aime),
    FOREIGN KEY (pseudo)      REFERENCES utilisateur(pseudo) ON DELETE CASCADE,
    FOREIGN KEY (pseudo_aime) REFERENCES utilisateur(pseudo) ON DELETE CASCADE
);

-- ---------------------------------------------------------
-- Table message  (classe Message)
-- ---------------------------------------------------------
CREATE TABLE message (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    expediteur    VARCHAR(50)  NOT NULL,
    destinataire  VARCHAR(50)  NOT NULL,
    texte         VARCHAR(500) NOT NULL,
    date_envoi    DATETIME     NOT NULL,
    FOREIGN KEY (expediteur)   REFERENCES utilisateur(pseudo) ON DELETE CASCADE,
    FOREIGN KEY (destinataire) REFERENCES utilisateur(pseudo) ON DELETE CASCADE
);

-- ---------------------------------------------------------
-- Donnees de depart (les memes que dans AppMain)
-- ---------------------------------------------------------
INSERT INTO utilisateur (pseudo, age, ville, est_verifie) VALUES
    ('U1', 23, 'Marseille', TRUE),
    ('U2', 22, 'Paris',     FALSE),
    ('U3', 25, 'Lyon',      FALSE);

INSERT INTO centre_interet (pseudo, interet) VALUES
    ('U1', 'Football'),
    ('U1', 'Musique'),
    ('U2', 'Voyage'),
    ('U3', 'Cuisine');

-- U1 et U2 se likent mutuellement (= match), U1 like U3 (pas de match)
INSERT INTO aime (pseudo, pseudo_aime) VALUES
    ('U1', 'U2'),
    ('U2', 'U1'),
    ('U1', 'U3');

INSERT INTO message (expediteur, destinataire, texte, date_envoi) VALUES
    ('U1', 'U2', 'Salut U2 !',        '2026-12-18 10:00:00'),
    ('U2', 'U1', 'Salut U1, ca va ?', '2026-12-18 10:01:00'),
    ('U1', 'U2', 'Oui et toi ?',      '2026-12-18 10:02:00');

-- Requete pour voir les matchs de U1 :
-- SELECT a1.pseudo_aime FROM aime a1
-- JOIN aime a2 ON a1.pseudo = a2.pseudo_aime AND a1.pseudo_aime = a2.pseudo
-- WHERE a1.pseudo = 'U1';
