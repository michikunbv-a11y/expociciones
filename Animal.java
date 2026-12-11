package animales;

public abstract class Animal {

    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public abstract void hacerSonido();

    public void presentarse() {
        System.out.println("Hola, soy " + nombre);
    }
}
