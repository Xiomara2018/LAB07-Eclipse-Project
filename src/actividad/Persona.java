package actividad;

public class Persona {
 protected String nombre;
 protected String telefono;
 protected String direccion;

 public Persona(String nombre, String telefono, String direccion) {
     this.nombre = nombre;
     this.telefono = telefono;
     this.direccion = direccion;
 }

 public String getNombre() {
     return this.nombre;
 }

 @Override
 public String toString() {
     return "Nombre: \t" + this.nombre + "\nTeléfono: \t" + this.telefono + "\nDirección: \t" + this.direccion + "\n";
 }
}