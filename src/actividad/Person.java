// Person.java
package actividad;

import java.io.Serializable;

// La superclase también debe implementar Serializable
public class Person implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1163099891782209991L;
	@SuppressWarnings("unused")
	private String nif;
    @SuppressWarnings("unused")
	private String nombre;
    @SuppressWarnings("unused")
	private int edad;

    public Person(String nif, String nombre, int edad) {
        this.nif = nif;
        this.nombre = nombre;
        this.edad = edad;
    }

    public Person() {} // Constructor vacío
}