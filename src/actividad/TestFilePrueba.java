package actividad;
import java.io.FileInputStream;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class TestFilePrueba {

    public static void main(String[] args) {
        // Es una buena práctica correr las interfaces gráficas de esta forma
        SwingUtilities.invokeLater(() -> {
            byte b[] = new byte[1024];
            String s = "";

            // Usamos try-with-resources para que el archivo se cierre automáticamente
            // Se corrigió la ruta para que lea el archivo desde la raíz del proyecto
            try (FileInputStream file = new FileInputStream("TestFile.java")) {
                file.read(b); // Lee el contenido del archivo en el arreglo de bytes
                s = new String(b).trim(); // Convierte los bytes a String y quita espacios extra
            } catch (IOException e) {
                s = "Error al leer el archivo: " + e.getMessage();
            }

            // Crear y configurar la ventana
            ViewFile view = new ViewFile(s);
            view.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            view.pack(); // Ajusta el tamaño de la ventana al contenido
            view.setLocationRelativeTo(null); // Centra la ventana en la pantalla
            view.setVisible(true); // Hace visible la ventana
        });
    }
}