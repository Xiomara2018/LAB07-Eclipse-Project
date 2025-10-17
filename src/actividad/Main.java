package actividad;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String cadena;

        // Se cambió "c:/ficheros/datos.txt" a simplemente "datos.txt"
        // para que el archivo se cree en la carpeta de tu proyecto.
        try (PrintWriter salida = new PrintWriter("datos.txt")) { // try with resources
            System.out.println("Introduce texto. Para acabar introduce la cadena FIN:");
            cadena = sc.nextLine();
            while (!cadena.equalsIgnoreCase("FIN")) {
                salida.println(cadena);
                cadena = sc.nextLine();
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        
        sc.close(); // Buena práctica: cerrar el scanner al final.
    }
}