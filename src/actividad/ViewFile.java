package actividad;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

// Esta clase define la ventana que mostrará el texto.
public class ViewFile extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = -1737853301732931000L;
	private JTextArea areaTexto;

    public ViewFile(String s) { // El constructor recibe el texto del archivo
        super("Mostrando el contenido de un archivo"); // Título de la ventana

        areaTexto = new JTextArea(s, 20, 50); // Crea el área de texto con el contenido
        areaTexto.setEditable(false); // Para que no se pueda editar el texto

        // Se añade un JScrollPane para poder deslizar si el texto es muy largo
        add(new JScrollPane(areaTexto));
    }
}