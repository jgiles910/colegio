package colegio;

public class Alumno {

	private String nombre;
	private int edad;
	private String [] cursos;
	

	public Alumno() {}
	
	public Alumno (String nombre, int edad) {
		this.edad = edad;
		this.nombre = nombre;
		this.cursos = new String[0];
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public String[] getCurso() {
		return cursos;
	}
	
	public void agregarCurso(String curso) {
		//crear un nuevo array con una posicion mas
		String[] nuevoArray = new String[cursos.length +1];
		
		for (int i = 0; i < cursos.length; i++) {
			nuevoArray[i] = cursos[i];
		}
		//añadir el nuevo curso al final
		nuevoArray[cursos.length] = curso;
		//reemplazar el array original
		this.cursos = nuevoArray;
		
		//-------Forma eficiente---------	
		/* String[] nuevoArray = Arrays.copyOf(cursos, cursos.length + 1); 
		 * nuevoArray[cursos.length] = curso;
		 * cursos = nuevoArray;
		 * */
	}
	
	
	public void eliminarCurso(String curso) {
		//crear un nuevo array con una posicion menos
		String[] nuevoArray = new String[cursos.length -1];
		
		 boolean eliminado = false;
		 int index = 0;
		 
		for (int i = 0; i < cursos.length; i++) {
			
			if(cursos[i].equals(curso)){
				//saltar este elemento (lo "eliminamos")
				eliminado = true;
				continue;
			}
			//copias los demas elementos
			if(index<nuevoArray.length) {
				nuevoArray[index] = cursos[i];
				index ++;
			}
		}
		//reemplazar el array original
		this.cursos = nuevoArray;
		
	}
	
}
