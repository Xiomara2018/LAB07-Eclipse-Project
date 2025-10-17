// PruebaJFileChooser.java
package actividad;

import java.io.IOException;
import javax.swing.JFrame;

public class PruebaJFileChooser {
    public static void main(String[] args) throws IOException {
        // Crea y muestra la ventana de la aplicación
        DemoJFileChooser aplicacion = new DemoJFileChooser();
        aplicacion.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        aplicacion.setSize(400, 400);
        aplicacion.setLocationRelativeTo(null); // Centra la ventana
        aplicacion.setVisible(true);
    }
}