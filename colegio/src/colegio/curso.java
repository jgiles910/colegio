package colegio;

import java.util.ArrayList;

public class curso  {
	
		private String titulo;
		private String descripcion;
		private String profesor;
		private ArrayList<Alumno> alumnosList;
	
		public curso() {};
	
		public curso (String titulo, String descripcion, String profesor) {

			this.titulo = titulo;
			this.descripcion = descripcion;
			this.profesor = profesor;
			this.alumnosList = new ArrayList<>();
		}
		
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getProfesor() {
		return profesor;
	}
	public void setProfesor(String profesor) {
		this.profesor = profesor;
	}
	
	public ArrayList<Alumno> getAlumnosList() {
		return alumnosList;
	}

	public void setAlumnosList(ArrayList<Alumno> alumnosList) {
		this.alumnosList = alumnosList;
	}

	public void agregarAlumno(Alumno alumno) {
		this.alumnosList.add(alumno);
	}
	
	public void eliminarAlumno(Alumno alumno) {
		this.alumnosList.remove(alumno);
	}
	public void visualizarDatos() {
		System.out.println("Cursos");
		System.out.println("Titulo: " + titulo);
		System.out.println("");
	}
	
}
