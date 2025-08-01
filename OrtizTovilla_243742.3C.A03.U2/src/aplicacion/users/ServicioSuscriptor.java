package aplicacion.users;

import Conexion.Subscriptor_conexion;
import entidades.users.Subscriptor;
import java.util.ArrayList;
import java.util.Optional;

public class ServicioSuscriptor {

    private static Subscriptor_conexion conexion = null;

    public ServicioSuscriptor() {
        this.conexion = new Subscriptor_conexion();
        this.conexion.conectar();
    }

    public boolean addSuscriptor(Subscriptor suscriptor) {
        // Llama a la función de insertar en la BD
        return conexion.insertarSuscriptor(
                suscriptor.getIDENTIFICADOR(),
                suscriptor.getNombre(),
                suscriptor.getApellidos(),
                suscriptor.getContacto(),
                suscriptor.getMEMBRESIA(),
                suscriptor.isActive(),
                suscriptor.getNivel()
        );
    }

    public void listarSuscriptores() {
        conexion.consultarSuscriptores();
    }

    public boolean actualizarSuscriptor(Subscriptor suscriptor) {
        return conexion.actualizarSuscriptor(
                suscriptor.getIDENTIFICADOR(),
                suscriptor.getNombre(),
                suscriptor.getApellidos(),
                suscriptor.getContacto(),
                suscriptor.getMEMBRESIA(),
                suscriptor.isActive(),
                suscriptor.getNivel()
        );
    }

    public boolean eliminarSuscriptor(int id) {
        return conexion.eliminarSuscriptor(id);
    }

    public void cerrarConexion() {
        conexion.cerrar();
    }
    public static Optional<Subscriptor> findSuscriptor(int id) {
        // Aquí podrías implementar una búsqueda en la base de datos
        ArrayList<Subscriptor> suscriptores = conexion.consultarSuscriptores1();
        Optional<Subscriptor> suscriptor = suscriptores.stream()
                .filter(s -> s.getIDENTIFICADOR() == id)
                .findFirst();
        if (suscriptor.isPresent()) {
            return Optional.of(suscriptor.get());
        }
        return suscriptor;
    }
}