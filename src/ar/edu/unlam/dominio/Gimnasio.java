package ar.edu.unlam.dominio;

public class Gimnasio {

	private String nombre;
	private Integer capacidad;

	public Gimnasio() {

	}

	public Gimnasio(String nombre) {
		// TODO Auto-generated constructor stub
		this.nombre = nombre;
		this.capacidad=capacidad;
	}

	public String getNombre() {
		return this.nombre;
	}
	
	public Integer getCapacidad() {
		return 50;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;

	}
}
