package utils;

import aplicacion.users.ServicioInstructor;
import entidades.users.Instructor;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class MenuInstructor {

    private final ServicioInstructor servicioInstructor;

    public MenuInstructor() {

        this.servicioInstructor = new ServicioInstructor();

    }
    // En MenuInstructor.java
    public void startMenuInstructor() {
        int option;
        do {
            System.out.println("Menú de Instructores");
            System.out.println("1. Listar Instructores");
            System.out.println("2. Añadir Instructor");
            System.out.println("3. Eliminar Instructor");
            System.out.println("4. Buscar un Instructor");
            System.out.println("5. Actualizar Instructor");
            System.out.println("0. Salir");

            option = selectOption();

            switch (option) {
                case 1:
                    System.out.println(servicioInstructor.listarInstructors());
                    break;
                case 2:
                    Instructor newInstructor = UserOperations.capturarInstructor(
                            this.servicioInstructor.getNextIdentifierAvailable()
                    );
                    if(this.servicioInstructor.addInstructor(newInstructor))
                        System.out.println("Instructor agregado correctamente");
                    break;
                case 3:
                    int idEliminar = selectOption();
                    if(this.servicioInstructor.deleteInstructor(idEliminar))
                        System.out.println("Instructor eliminado correctamente");
                    else
                        System.out.println("No se pudo eliminar el instructor");
                    break;
                case 4:
                    int idInstructor = selectOption();
                    System.out.println(servicioInstructor.findInstructor(idInstructor));
                    break;
                case 5:
                    int idActualizar = selectOption();
                    Instructor instructorExistente = servicioInstructor.findInstructor(idActualizar);
                    if (instructorExistente != null) {
                        Instructor updatedInstructor = UserOperations.capturarInstructor(idActualizar);
                        if(servicioInstructor.actualizarInstructor(updatedInstructor)) {
                            System.out.println("Instructor actualizado correctamente");
                        } else {
                            System.out.println("No se pudo actualizar el instructor");
                        }
                    } else {
                        System.out.println("Instructor no encontrado");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del menú de instructores...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (option != 0);
    }
    // In MenuInstructor.java
    public ServicioInstructor getServicioInstructor() {
        return this.servicioInstructor;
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
                //System.out.println("Esto se hace cada vez");
                if(!completed) {
                    sc.next();
                }else {
                    return num;
                }
            }
        }while(true);
    }
}
