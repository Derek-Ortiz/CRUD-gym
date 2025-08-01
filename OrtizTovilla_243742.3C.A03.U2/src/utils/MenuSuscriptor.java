package utils;

import aplicacion.users.ServicioSuscriptor;
import aplicacion.users.ServicioSuscriptor1;
import entidades.users.Subscriptor;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;

public class MenuSuscriptor {

    private final ServicioSuscriptor servicioSuscriptor;
    private final ServicioSuscriptor1 servicioSuscriptor1;

    public MenuSuscriptor() {

        this.servicioSuscriptor = new ServicioSuscriptor();
        this.servicioSuscriptor1 = new ServicioSuscriptor1();
    }
    // En MenuInstructor.java
    public void startMenuSuscriptor() {
        int option = 0;
        do {
            System.out.println("1. Listar Suscriptores");
            System.out.println("2. Añadir Suscriptor");
            System.out.println("3. Eliminar Suscriptor");
            System.out.println("4. Buscar un Suscriptor");
            System.out.println("5. Actualizar Suscriptor");
            System.out.println("0. Salir");

            int optionSuscriptor = selectOption();

            switch (optionSuscriptor) {
                case 1:
                    servicioSuscriptor.listarSuscriptores();
                    break;
                case 2:
                    Subscriptor newSubscriptor = UserOperations.capturarSuscriptor(0); // Ajusta el id según tu lógica
                    if(servicioSuscriptor.addSuscriptor(newSubscriptor))
                        System.out.println("Suscriptor agregado correctamente");
                    break;
                case 3:
                    int idEliminar = selectOption();
                    if(servicioSuscriptor.eliminarSuscriptor(idEliminar))
                        System.out.println("Suscriptor eliminado correctamente");
                    break;
                case 4:
                    int idBuscar = selectOption();
                    Optional<Subscriptor> suscriptorExistente = servicioSuscriptor.findSuscriptor(idBuscar);
                    if (suscriptorExistente.isPresent()) {
                        System.out.println("Suscriptor encontrado: " + suscriptorExistente);
                    } else {
                        System.out.println("Suscriptor no encontrado");
                    }
                    break;
                case 5:

                    int idActualizar = selectOption();
                    Optional<Subscriptor> suscriptorExistente1 = servicioSuscriptor.findSuscriptor(idActualizar);

                    if (suscriptorExistente1.isPresent()) {
                        System.out.println("Suscriptor encontrado: " + suscriptorExistente1);
                        Subscriptor suscriptorActualizado = UserOperations.capturarSuscriptor(idActualizar);
                        if (servicioSuscriptor.actualizarSuscriptor(suscriptorActualizado)) {
                            System.out.println("Suscriptor actualizado correctamente");
                        } else {
                            System.out.println("Error al actualizar el suscriptor");
                        }
                    } else {
                        System.out.println("Suscriptor no encontrado con ID: " + idActualizar);
                    }
                    break;

                case 0:
                    servicioSuscriptor.cerrarConexion();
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
