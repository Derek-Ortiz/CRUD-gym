package utils;

import aplicacion.users.ServicioCurso;
import aplicacion.users.ServicioSuscriptor;
import entidades.cursos.Curso;
import entidades.users.Subscriptor;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;

public class MenuCurso {

    private final ServicioCurso servicioCurso;
    private final ServicioSuscriptor ServicioSuscriptor1;
    private MenuInstructor menuInstructor = null;

    public MenuCurso(MenuInstructor menuInstructor) {
        this.servicioCurso = new ServicioCurso();
        this.ServicioSuscriptor1 = new ServicioSuscriptor();
        this.menuInstructor = menuInstructor; // <-- Asignación correcta
    }

    public void startMenuCurso() {
        int option = 0;
        do {
            System.out.println("1. Listar Cursos");
            System.out.println("2. Añadir Curso");
            System.out.println("3. Eliminar Curso");
            System.out.println("4. Buscar un Curso");
            System.out.println("5. Agregar Suscriptor a Curso");
            System.out.println("0. Salir");

            int optionCurso = selectOption();

            switch (optionCurso) {
                case 1:
                    System.out.println(servicioCurso.listarCursos());
                    break;
                case 2:
                    Curso newCurso = UserOperations.capturarCurso(
                            this.servicioCurso.getNextIdentifierAvailable(),
                            this.menuInstructor.getServicioInstructor()
                    );
                    if (this.servicioCurso.addCurso(newCurso))
                        System.out.println("Curso agregado correctamente");
                    break;
                case 3:
                    // Eliminar curso
                    break;
                case 4:
                    int idCurso = selectOption();
                    System.out.println(servicioCurso.findCurso(idCurso));
                    break;
                case 5:
                    int idCursoAgregar = selectOption();
                    Curso curso = servicioCurso.findCurso(idCursoAgregar);
                    if (curso != null) {
                        int idSuscriptor = selectOption();
                        Optional<Subscriptor> suscriptorOpt = ServicioSuscriptor.findSuscriptor(idSuscriptor);
                        Subscriptor suscriptor = suscriptorOpt.orElse(null);
                        if (suscriptor != null) {
                            if (servicioCurso.agregarSuscriptorACurso(idCursoAgregar, suscriptor)) {
                                System.out.println("Suscriptor agregado al curso correctamente");
                            } else {
                                System.out.println("No se pudo agregar el suscriptor al curso");
                            }
                        } else {
                            System.out.println("Suscriptor no encontrado");
                        }
                    } else {
                        System.out.println("Curso no encontrado");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del menú de cursos...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (option != 0);
    }

    private int selectOption() {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Escriba una opción:\t");
            int num = 0;
            boolean completed = false;
            try {
                num = sc.nextInt();
                completed = true;
            } catch (InputMismatchException e) {
                System.out.println("Solo puedes escribir números");
            } catch (NoSuchElementException e) {
                System.out.println("Excepción 1");
            } finally {
                if (!completed) {
                    sc.next();
                } else {
                    return num;
                }
            }
        } while (true);
    }
}