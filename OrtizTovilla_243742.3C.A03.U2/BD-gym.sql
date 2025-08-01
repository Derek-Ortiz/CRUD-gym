DROP DATABASE IF EXISTS gym;
CREATE DATABASE gym;
USE gym;
CREATE TABLE suscriptor(identidicador INTEGER PRIMARY KEY, nombre VARCHAR(50), apellidos VARCHAR(50),
	contacto VARCHAR(50), menbresia VARCHAR(50), active VARCHAR(20), nivel INTEGER);