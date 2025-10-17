// DemoJFileChooser.java
package actividad;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class DemoJFileChooser extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = -1292875439605621511L;
	private final JTextArea areaSalida;

    public DemoJFileChooser() throws IOException {
        super("Demo de JFileChooser");
        areaSalida = new JTextArea();
        // Añade el área de texto a un panel con barras de desplazamiento
        add(new JScrollPane(areaSalida));
        // Llama al método que analiza la ruta seleccionada por el usuario
        analizarRuta();
    }

    private void analizarRuta() throws IOException {
        // Obtiene la ruta del archivo o directorio seleccionado
        Path ruta = obtenerRutaArchivoDirectorio();

        if (ruta != null && Files.exists(ruta)) {
            // Usa un StringBuilder para construir el texto a mostrar
            StringBuilder builder = new StringBuilder();
            builder.append(String.format("%s:%n", ruta.getFileName()));
            builder.append(String.format("%s un directorio%n", Files.isDirectory(ruta) ? "Es" : "No es"));
            builder.append(String.format("%s una ruta absoluta%n", ruta.isAbsolute() ? "Es" : "No es"));
            builder.append(String.format("Ultima modificacion: %s%n", Files.getLastModifiedTime(ruta)));
            builder.append(String.format("Tamanio: %s%n", Files.size(ruta)));
            builder.append(String.format("Ruta: %s%n", ruta));
            builder.append(String.format("Ruta absoluta: %s%n", ruta.toAbsolutePath()));

            if (Files.isDirectory(ruta)) {
                builder.append(String.format("%nContenido del directorio:%n"));
                // Itera a través del contenido del directorio
                try (DirectoryStream<Path> flujoDirectorio = Files.newDirectoryStream(ruta)) {
                    for (Path p : flujoDirectorio) {
                        builder.append(String.format("%s%n", p));
                    }
                }
            }
            areaSalida.setText(builder.toString()); // Muestra el resultado en el JTextArea
        } else {
            // Muestra un mensaje si el usuario cancela o el archivo no existe
            JOptionPane.showMessageDialog(this, ruta.getFileName() + " no existe.", "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Path obtenerRutaArchivoDirectorio() {
        JFileChooser selectorArchivos = new JFileChooser();
        // Permite seleccionar tanto archivos como directorios
        selectorArchivos.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        int resultado = selectorArchivos.showOpenDialog(this);

        // Si el usuario hace clic en Cancelar, termina el programa
        if (resultado == JFileChooser.CANCEL_OPTION) {
            System.exit(1);
        }

        // Devuelve el objeto Path que representa el archivo seleccionado
        return selectorArchivos.getSelectedFile().toPath();
    }
}