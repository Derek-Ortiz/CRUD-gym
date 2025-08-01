package utils;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Menu {

	/**
	 * Esta función inicia un menú para controlar
	 * las opciones del sistema
	 */

	private final MenuInstructor menuInstructor;
	private final MenuSuscriptor menuSuscriptor;
	private final MenuCurso menuCurso;

	public Menu() {
		this.menuInstructor = new MenuInstructor();
		this.menuSuscriptor = new MenuSuscriptor();
		this.menuCurso = new MenuCurso(this.menuInstructor); // Se pasa la instancia de MenuInstructor
	}

	public void startMenu() {
		int option = 0;

		do {
			System.out.println("Seleccione la opción según convenga\n");
			// Agregaciones
			System.out.println("1. Instructor");
			System.out.println("2. Suscriptor");
			System.out.println("3. Curso");
			System.out.println("0. Salir");

			option = selectOption();

			switch (option) {
				case 1:
					// Instructores
					menuInstructor.startMenuInstructor();
					break;
				case 2:
					// Suscriptores
					menuSuscriptor.startMenuSuscriptor();
					break;
				case 3:
					menuCurso.startMenuCurso();
					break;
				case 0:
					System.out.println("Saliendo del menú...");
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