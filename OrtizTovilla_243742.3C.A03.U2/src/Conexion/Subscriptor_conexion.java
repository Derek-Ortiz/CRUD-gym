package Conexion;

import entidades.users.Subscriptor;

import java.sql.*;
import java.util.ArrayList;

public class Subscriptor_conexion {
    private static final String URL = "jdbc:mariadb://localhost:3306/gym";
    private static final String USER = "root";
    //private static final String PASSWORD = ""; // Cambia si tienes contraseña

    private Connection conn;

    public boolean conectar() {
        try {
            conn = DriverManager.getConnection(URL, USER, null); // Cambia null por la contraseña si es necesario
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void cerrar() {
        try {
            if (conn != null && !conn.isClosed())
                conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Insertar un suscriptor
    public boolean insertarSuscriptor(int id, String nombre, String apellidos, String contacto, String membresia, String active, int nivel) {
        String sql = "INSERT INTO suscriptor (identificador, nombre, apellidos,contacto, menbresia, active, nivel ) VALUES (?, ? ,? , ?, ? ,? ,? )";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.setString(2, nombre);
            stmt.setString(3, apellidos);
            stmt.setString(4, contacto);
            stmt.setString(5, membresia);
            stmt.setString(6, "Active"); // Estado por defecto
            stmt.setInt(7, nivel); // Nivel por defecto
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public  ArrayList<Subscriptor> consultarSuscriptores1() {
        ArrayList<Subscriptor> lista = new ArrayList<>();
        String sql = "SELECT * FROM suscriptor";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Subscriptor s = new Subscriptor(
                        rs.getInt("identificador"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("contacto"),
                        rs.getString("menbresia"),
                        "Activo".equalsIgnoreCase(rs.getString("active")),
                        (byte) rs.getInt("nivel"),
                        new ArrayList<>()
                );
                lista.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;

    }

    // Consultar todos los suscriptores
    public ArrayList<Subscriptor> consultarSuscriptores() {
        ArrayList<Subscriptor> lista = new ArrayList<>();
        String sql = "SELECT * FROM suscriptor";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Subscriptor s = new Subscriptor(
                        rs.getInt("identificador"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("contacto"),
                        rs.getString("menbresia"),
                        "Activo".equalsIgnoreCase(rs.getString("active")),
                        (byte) rs.getInt("nivel"),
                        new ArrayList<>()
                );
                lista.add(s);
                // Si quieres seguir imprimiendo:
                System.out.println(
                        "ID: " + s.getIDENTIFICADOR() +
                                ", Nombre: " + s.getNombre() +
                                ", Apellidos: " + s.getApellidos() +
                                ", Contacto: " + s.getContacto() +
                                ", Membresia: " + s.getMEMBRESIA()
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Actualizar un suscriptor
    public boolean actualizarSuscriptor(int id, String nombre, String apellidos, String contacto, String membresia, String active, int nivel) {
        String sql = "UPDATE suscriptor SET nombre=?, apellidos=?,contacto=? , menbresia=?, active=?, nivel=? WHERE identificador=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, apellidos);
            stmt.setString(3, contacto);
            stmt.setString(4, membresia);
            stmt.setString(5, active);
            stmt.setInt(6, nivel);
            stmt.setInt(7, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar un suscriptor
    public boolean eliminarSuscriptor(int id) {
        String sql = "DELETE FROM suscriptor WHERE identificador=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}