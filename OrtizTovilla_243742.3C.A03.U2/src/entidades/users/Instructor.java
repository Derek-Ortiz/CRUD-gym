package entidades.users;

public class Instructor extends Usuario {
	
	private final int NUMERO;

	public Instructor(
			int identificador,
			int numero
			) {
		super(identificador);
		this.NUMERO = numero;
	}

	public Instructor(
			int identificador, 
			String nombre, 
			String apellidos, 
			String contacto, 
			int numero) {
		super(identificador, nombre, apellidos, contacto);
		this.NUMERO = numero;
		this.setNombre(nombre);
		this.setApellidos(apellidos);
		this.setContacto(contacto);

	}

	public int getNumero() {
		return this.NUMERO;
	}


	public int getNUMERO() {
		return NUMERO;
	}
	public String mostrarInfo() {
		return "Instructor{id=" + this.getIdentificador() + ", nombre='" + this.getNombre() + "', apellidos='" + this.getApellidos() +
				"', contacto='" + this.getContacto() + "', numero=" + this.NUMERO + "}";
	}

	private String getIdentificador() {
		return String.valueOf(this.getIDENTIFICADOR());
	}


}
