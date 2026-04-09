package Encapsulacion;

public class Main {
    public static void main(String[] args) {
        Persona p1 = new Persona("Juan", "Pérez", 25);
        Persona p2 = new Persona("Ana", "López", -5); // edad inválida

        p1.mostrar();
        System.out.println("------------------");
        p2.mostrar();
    }
}
