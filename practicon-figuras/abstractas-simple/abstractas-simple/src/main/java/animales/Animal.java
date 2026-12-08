package animales;

// Clase abstracta: es una plantilla, NO se puede hacer "new Animal(...)"
public abstract class Animal {

    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto: sin cuerpo. Cada animal decide cómo suena.
    public abstract void hacerSonido();

    // Método concreto: ya tiene código y todos los animales lo heredan.
    public void presentarse() {
        System.out.println("Hola, soy " + nombre);
    }
}
