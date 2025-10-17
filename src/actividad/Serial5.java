// Serial5.java
package actividad;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serial5 {

    public static void main(String[] args) {
        
        // Usamos try-with-resources para que los archivos se cierren automáticamente
        try (FileOutputStream fos = new FileOutputStream("alumnos.dat");
             ObjectOutputStream salida = new ObjectOutputStream(fos)) {

            // Creamos los objetos a guardar
            Fecha f1 = new Fecha(5, 9, 2011);
            Alumno a1 = new Alumno("12345678A", "Lucas González", 20, f1);

            Fecha f2 = new Fecha(7, 9, 2011);
            Alumno a2 = new Alumno("98765432B", "Anacleto Jiménez", 19, f2);

            Fecha f3 = new Fecha(8, 9, 2011);
            Alumno a3 = new Alumno("78234212Z", "María Zapata", 21, f3);

            // Escribimos los objetos Alumno en el archivo
            salida.writeObject(a1);
            salida.writeObject(a2);
            salida.writeObject(a3);
            
            System.out.println("Archivo 'alumnos.dat' creado con éxito.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}