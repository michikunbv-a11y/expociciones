package animales;

public class Main {

    public static void main(String[] args) {

        Animal[] animales = {
            new Perro("Firulais"),
            new Gato("Michi")
        };

        for (Animal a : animales) {
            a.presentarse();   
            a.hacerSonido();   
            System.out.println("-----");
        }
    }
}
