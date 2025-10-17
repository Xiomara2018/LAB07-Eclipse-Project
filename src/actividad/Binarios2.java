package actividad;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Binarios2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double[][] matriz;
        int filas, columnas;

        // Pedir número de filas, asegurando que sea mayor que 0
        do {
            System.out.print("Número de filas: ");
            filas = sc.nextInt();
        } while (filas <= 0);

        // Pedir número de columnas, asegurando que sea mayor que 0
        do {
            System.out.print("Número de columnas: ");
            columnas = sc.nextInt();
        } while (columnas <= 0);

        // Crear la matriz con las dimensiones dadas
        matriz = new double[filas][columnas];

        // Leer los datos de la matriz desde el teclado
        System.out.println("Introduce los datos de la matriz:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("matriz[" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        // Usar try-with-resources para escribir en el archivo
        // El archivo se creará en la carpeta del proyecto y se cerrará automáticamente
        try (FileOutputStream fos = new FileOutputStream("matriz.dat");
             DataOutputStream salida = new DataOutputStream(fos)) {

            // Escribir el número de filas y columnas en el fichero
            salida.writeInt(filas);
            salida.writeInt(columnas);

            // Escribir la matriz en el fichero
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    salida.writeDouble(matriz[i][j]);
                }
            }
            System.out.println("\nMatriz guardada correctamente en matriz.dat");

        } catch (IOException e) {
            System.out.println("Error de E/S: " + e.getMessage());
        }
        
        sc.close(); // Cerrar el scanner
    }
}