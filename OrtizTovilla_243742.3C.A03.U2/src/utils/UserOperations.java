package utils;

import java.util.ArrayList;
import java.util.Scanner;

import aplicacion.users.ServicioInstructor;
import entidades.users.Instructor;
import entidades.users.Subscriptor;
import entidades.users.Usuario;
import entidades.cursos.Curso;

public class UserOperations {

	private static final Scanner SC = new Scanner(System.in);
	
	public static Usuario capturarUsuario(int identificador_asignado) {
		System.out.println("Añadir nombres:\t");
		String nombre = SC.next();
		System.out.println("Añadir apellidos:\t");
		String apellidos = SC.next();
		System.out.println("Añadir método de contacto:\t");
		String contacto = SC.next();
		
		return new Usuario(identificador_asignado, nombre, apellidos, contacto);
	}
	public static Instructor capturarInstructor(int identificador_asignado) {
		System.out.println("Añadir nombres:\t");
		String nombre = SC.next();
		System.out.println("Añadir apellidos:\t");
		String apellidos = SC.next();
		System.out.println("Añadir método de contacto:\t");
		String contacto = SC.next();
		System.out.println("Añadir número de instructor:\t");
		int numero = SC.nextInt();

		return new Instructor(identificador_asignado,nombre, apellidos, contacto, numero);
	}
	public static Subscriptor capturarSuscriptor(int indentifcador_asignado) {
		System.out.println("Añadir nombres:\t");
		String nombre = SC.next();
		System.out.println("Añadir apellidos:\t");
		String apellidos = SC.next();
		System.out.println("Añadir método de contacto:\t");
		String contacto = SC.next();
		System.out.println("Añadir membresía:\t");
		String membresia = SC.next();
		System.out.println("Añadir estado (true/false):\t");
		boolean active = SC.nextBoolean();
		System.out.println("Añadir nivel (0-10):\t");
		byte nivel = SC.nextByte();

		return new Subscriptor(indentifcador_asignado, nombre, apellidos, contacto, membresia, active, nivel, null);
	}
	// En UserOperations.java
	public static Curso capturarCurso(int identificador_asignado, ServicioInstructor servicioInstructor) {
		System.out.println("Añadir periodo:\t");
		String periodo = SC.next();
		System.out.println("Añadir información:\t");
		String informacion = SC.next();
		System.out.print("Ingrese el ID del instructor: ");
		int idInstructor = SC.nextInt();
		Instructor instructor = servicioInstructor.findInstructor(idInstructor);
		if (instructor == null) {
			System.out.println("Instructor no encontrado. No se puede crear el curso.");
			return null;
		}
		return new Curso(identificador_asignado, periodo, informacion, new ArrayList<>(), instructor);
	}

}
