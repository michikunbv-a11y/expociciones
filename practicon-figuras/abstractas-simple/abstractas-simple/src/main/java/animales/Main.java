package animales;

public class Main {

    public static void main(String[] args) {

        // Animal a = new Animal("x");   // ERROR: no se puede instanciar una clase abstracta

        // Variable de tipo Animal, objetos distintos (polimorfismo)
        Animal[] animales = {
            new Perro("Firulais"),
            new Gato("Michi")
        };

        for (Animal a : animales) {
            a.presentarse();   // método concreto (heredado)
            a.hacerSonido();   // método abstracto (cada uno el suyo)
            System.out.println("-----");
        }
    }
}
