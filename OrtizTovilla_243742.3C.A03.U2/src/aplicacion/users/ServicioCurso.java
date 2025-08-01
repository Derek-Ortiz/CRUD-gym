package aplicacion.users;

import java.util.ArrayList;
import java.util.Optional;

import entidades.users.Subscriptor;
import entidades.cursos.Curso;

public class ServicioCurso {
    private final ArrayList<Curso> cursos;
    private int numeroDisponible;

    public ServicioCurso() {
        this.numeroDisponible = 1;
        this.cursos = new ArrayList<Curso>();
    }

    public String listarCursos() {
        if (cursos.isEmpty()) {
            return "No hay cursos registrados.";
        }
        StringBuilder sb = new StringBuilder();
        for (Curso curso : cursos) {
            sb.append("Curso: ").append(curso.getNUMERO()).append("\n");
            sb.append("  Periodo: ").append(curso.getPeriodo()).append("\n");
            sb.append("  Información: ").append(curso.getInformacion()).append("\n");
            // Nombre del instructor
            String nombreInstructor = (curso.getInfoInstructor() != null) ? curso.getInfoInstructor() : "Sin instructor";
            sb.append("  Instructor: ").append(nombreInstructor).append("\n");
            // Nombres de los suscriptores
            if (curso.listarSubscriptores() != null && !curso.listarSubscriptores().equals("No hay subscritores en esta clase")) {
                sb.append("  Suscriptores:\n");
                for (String linea : curso.listarSubscriptores().split("\n")) {
                    if (!linea.trim().isEmpty()) {
                        sb.append("    ").append(linea.trim()).append("\n");
                    }
                }
            } else {
                sb.append("  Suscriptores: Ninguno\n");
            }
            sb.append("\n");
        }
        return sb.toString();
    }



    public ArrayList<Curso> getAllCursos() {
        return this.cursos;
    }

    public Curso findCurso(int numero) {
        Optional<Curso> curso = this.cursos.stream()
            .filter(obj -> obj.getNUMERO() == numero)
            .findFirst();

        return curso.isPresent() ? curso.get() : null;
    }

    public boolean addCurso(Curso curso) {
        if (!repeatedCurso(curso)) {
            this.cursos.add(curso);
            this.numeroDisponible++;
            return true;
        }
        return false;
    }

    public boolean deleteCurso(int numeroCurso) {
        if (this.cursos.isEmpty()) {
            return false;
        }
        Curso curso = this.findCurso(numeroCurso);
        if (curso != null) {
            return this.cursos.remove(curso);
        }
        return false;
    }

    public boolean repeatedCurso(Curso curso) {
        if (this.cursos.size() == 0) {
            return false;
        }
        return this.cursos.contains(curso);
    }
    public boolean agregarSuscriptorACurso(int idCurso, Subscriptor suscriptor) {
        Curso curso = findCurso(idCurso);
        if (curso != null && suscriptor != null) {
            return curso.addSubscriptor(suscriptor);
        }
        return false;
    }


    public int getNextIdentifierAvailable() {
        return this.numeroDisponible;
    }
}
