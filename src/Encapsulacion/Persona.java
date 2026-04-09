package Encapsulacion;

public class Persona {
    // Atributos privados
    private String nombre;
    private String apellido;
    private int edad;

    // Constructor
    public Persona(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        setEdad(edad); // usamos el setter para validar
    }

    // Getter y Setter para nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter y Setter para apellido
    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    // Getter para edad
    public int getEdad() {
        return edad;
    }

    // Setter con validación
    public void setEdad(int edad) {
        if (edad < 0) {
            System.out.println("Edad inválida. Se asignará 0.");
            this.edad = 0;
        } else {
            this.edad = edad;
        }
    }

    // Método para mostrar datos
    public void mostrar() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Edad: " + edad);
    }
}
