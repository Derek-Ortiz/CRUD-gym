package aplicacion.users;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import entidades.users.Instructor;
import entidades.users.Usuario;


public class ServicioInstructor {
    private final ArrayList<Instructor> instructors;
    private int id;

    public  ServicioInstructor() {
        this.id = 1;
        this.instructors = new ArrayList<Instructor>();
    }
    public String listarInstructors() {
        if (this.instructors.isEmpty()) {
            return "No hay instructores registrados.";
        }else{
            StringBuilder instructors = new StringBuilder("Lista de instructores:\n");
            this.instructors.forEach((instructor)->{
                instructors.append("\t").append(instructor);
            });
            return instructors.toString();
        }

    }
    public List<Instructor> getAllInstructors() {
        return new ArrayList<>(this.instructors);
    }
    public Instructor findInstructor(int identificador) {
            Optional<Instructor> instructor = this.instructors.stream()
                .filter(obj -> obj.getIDENTIFICADOR() == identificador)
                .findFirst();

            return instructor.isPresent() ? instructor.get() : null;
    }
    public boolean addInstructor(Instructor instructor) {
        if (!repeatedInstructor(instructor)) {
            this.instructors.add(instructor);
            this.id++;
            return true;
        }
        return false;
    }
    public boolean deleteInstructor(int idInstructor) {
        if (this.instructors.isEmpty()) {
            return false;
        }
        Instructor instructor = this.findInstructor(idInstructor);
        if (instructor != null) {
            return this.instructors.remove(instructor);
        }
        return false;
    }

    public int getNextIdentifierAvailable() {
        return this.id;
    }
    public boolean repeatedInstructor(Instructor instructor) {
        return this.instructors.stream()
                .anyMatch(i -> i.getIDENTIFICADOR() == instructor.getIDENTIFICADOR());
    }

    public String listAllInstructors() {
        if (this.instructors.isEmpty()) {
            return "No hay instructores registrados.";
        }else{
            StringBuilder instructors = new StringBuilder("Lista de instructores:\n");

            this.instructors.forEach((instructor)->{
                instructors.append("\t").append(instructor);
            });

            return instructors.toString();

        }
    }
    public boolean actualizarInstructor(Instructor instructorActualizado) {
        for (int i = 0; i < instructors.size(); i++) {
            if (instructors.get(i).getIDENTIFICADOR() == instructorActualizado.getIDENTIFICADOR()) {
                instructors.set(i, instructorActualizado);
                return true;
            }
        }
        return false;
    }
}
