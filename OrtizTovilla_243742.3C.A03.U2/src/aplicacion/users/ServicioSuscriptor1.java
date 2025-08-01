package aplicacion.users;

import java.util.ArrayList;
import java.util.Optional;

import entidades.users.Subscriptor;

public class ServicioSuscriptor1 {

    private final ArrayList<Subscriptor> suscriptores;
    private int id;

    public ServicioSuscriptor1() {
        this.id = 1;
        this.suscriptores = new ArrayList<Subscriptor>();
    }
    public String listarSuscriptores() {
        if (this.suscriptores.isEmpty()) {
            return "No hay suscriptores registrados.";
        }else{
            StringBuilder sb = new StringBuilder("Lista de suscriptores:\n");
            this.suscriptores.forEach((suscriptor) -> {
                sb.append("\t").append(suscriptor).append("\n");
            });
            return sb.toString();
        }

    }
    public ArrayList<Subscriptor> getAllSuscriptores() {
        return this.suscriptores;
    }
    public Subscriptor findSuscriptor(int identificador) {
        Optional<Subscriptor> suscriptor = this.suscriptores.stream()
            .filter(obj -> obj.getIDENTIFICADOR() == identificador)
            .findFirst();

        return suscriptor.isPresent() ? suscriptor.get() : null;
    }
    public boolean addSuscriptor(Subscriptor suscriptor) {
        if (!repeatedSuscriptor(suscriptor)) {
            this.suscriptores.add(suscriptor);
            this.id++;
            return true;
        }
        return false;
    }
    public boolean deleteSuscriptor(int idSuscriptor) {
        if (this.suscriptores.isEmpty()) {
            return false;
        }
        Subscriptor suscriptor = this.findSuscriptor(idSuscriptor);
        if (suscriptor != null) {
            return this.suscriptores.remove(suscriptor);
        }
        return false;
    }

    public boolean repeatedSuscriptor(Subscriptor suscriptor) {
        if(this.suscriptores.size() == 0) {
            return false;
        }

        return this.suscriptores.contains(suscriptor);
    }
    public int getNextIdentifierAvailable() {
        return this.id;
    }


    public String listAllSuscriptores() {
        StringBuilder suscriptores = new StringBuilder("Lista de suscriptores:\n");
        this.suscriptores.forEach((suscriptor)->{
            suscriptores.append("\t").append(suscriptor);
        });

        return suscriptores.toString();
    }
}
