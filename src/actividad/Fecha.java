// Fecha.java
package actividad;

import java.io.Serializable;

public class Fecha implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 2625337030101932069L;
	private int dia;
    private int mes;
    private int anio; // Se corrigió el nombre de la variable para seguir convenciones

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }
    
    // Getters y Setters (opcional para este ejercicio, pero buena práctica)
    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAnio() { return anio; }
}