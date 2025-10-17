// Agenda.java
package actividad;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class Agenda {
    ArrayPersona lista;
    FileInputStream agendaFile;
    final int longLinea = 32;

    public Agenda() {
        this.lista = this.cargaContactos();
    }

    // Inicia el bucle de búsqueda
    public void bucle() {
        String nombre;
        System.out.println("Introduce un nombre a buscar o <Enter> para salir:");
        try {
            while (!(nombre = leeEntrada(System.in)).equals("")) {
                lista.printArray(nombre);
                System.out.println("Introduce un nombre o <Enter> para salir:");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Lee una línea de texto desde un InputStream
    private String leeEntrada(InputStream entrada) throws IOException {
        byte chars[] = new byte[longLinea];
        int contador = 0;
        int bytesleidos = 0;
        while (contador < longLinea && (bytesleidos = entrada.read()) != -1 && bytesleidos != '\n') {
            chars[contador++] = (byte) bytesleidos;
        }
        if (bytesleidos == -1 && contador == 0) {
            return null; // Fin del archivo
        }
        return new String(chars, 0, contador).trim();
    }
    
    // Lee un solo objeto Persona del archivo
    private Persona cargaAgenda() throws IOException {
        String nombre = leeEntrada(agendaFile);
        if (nombre == null) {
            return null;
        }
        String telefono = leeEntrada(agendaFile);
        String direccion = leeEntrada(agendaFile);
        return new Persona(nombre, telefono, direccion);
    }

    // Carga todos los contactos desde el archivo
    private ArrayPersona cargaContactos() {
        ArrayPersona directorio = new ArrayPersona();
        Persona nuevaPersona;
        try {
            // Se cambia la ruta para que busque el archivo en la raíz del proyecto
            agendaFile = new FileInputStream("agenda.txt"); 
            while (true) {
                nuevaPersona = cargaAgenda();
                if (nuevaPersona == null) {
                    return directorio; // Fin del archivo
                }
                directorio.addArray(nuevaPersona);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo agenda.txt");
        } catch (Exception e) {
            System.out.println("Error en la carga de los contactos: " + e.getMessage());
        }
        return directorio;
    }
}