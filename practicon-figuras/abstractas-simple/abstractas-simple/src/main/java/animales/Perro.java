package animales;

public class Perro extends Animal {

    public Perro(String nombre) {
        super(nombre); // llama al constructor de Animal
    }

    @Override
    public void hacerSonido() {
        System.out.println("Guau guau");
    }
}
