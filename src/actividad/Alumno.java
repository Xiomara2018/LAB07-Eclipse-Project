// Alumno.java
package actividad;

// Se actualizó para que herede de Person en lugar de Persona
public class Alumno extends Person {
    /**
	 * 
	 */
	private static final long serialVersionUID = 4699692833302363773L;
	private Fecha fechaMatricula;

    public Alumno(String nif, String nombre, int edad, Fecha fechaMatricula) {
        super(nif, nombre, edad);
        this.fechaMatricula = fechaMatricula;
    }

    public Alumno() {} // Constructor vacío

    public Fecha getFechaMatricula() {
        return fechaMatricula;
    }
}