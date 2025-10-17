package actividad;

public class ArrayPersona {
    public Persona[] arreglo;
    private int tamano = 0; // Para llevar la cuenta de cuántos contactos hay
    final int max = 128; // Tamaño máximo del arreglo

    public ArrayPersona() {
        this.arreglo = new Persona[this.max];
    }

    // Busca y muestra una persona por su nombre
    public void printArray(String nombre) {
        boolean encontrado = false;
        for (int i = 0; i < this.tamano; i++) {
            if (this.arreglo[i].getNombre().equalsIgnoreCase(nombre)) {
                System.out.println(this.arreglo[i]);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Contacto no encontrado.");
        }
    }

    // Añade una persona al arreglo
    public void addArray(Persona persona) {
        if (this.tamano >= this.max) {
            System.out.println("Agenda llena, no se pueden añadir más contactos.");
            return; // Usamos return en lugar de System.exit
        }
        this.arreglo[this.tamano] = persona;
        this.tamano++;
    }
}